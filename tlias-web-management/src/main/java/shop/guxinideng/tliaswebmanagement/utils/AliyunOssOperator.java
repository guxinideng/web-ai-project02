package shop.guxinideng.tliaswebmanagement.utils;

import com.aliyun.oss.ClientBuilderConfiguration;
import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.common.auth.CredentialsProviderFactory;
import com.aliyun.oss.common.comm.SignVersion;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;
import java.util.UUID;

@Component
public class AliyunOssOperator {

    @Value("${aliyun.oss.endpoint}")
    private String endpoint;

    @Value("${aliyun.oss.region}")
    private String region;

    @Value("${aliyun.oss.bucket}")
    private String bucket;

    public String upload(byte[] content, String originalFilename) throws Exception {

        // 起一个不重复的名字
        String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
        String objectName = UUID.randomUUID() + suffix;

        // 连接 OSS，密钥从环境变量里读
        var provider = CredentialsProviderFactory.newEnvironmentVariableCredentialsProvider();
        var config = new ClientBuilderConfiguration();
        config.setSignatureVersion(SignVersion.V4);
        OSS ossClient = OSSClientBuilder.create()
                .endpoint(endpoint)
                .region(region)
                .credentialsProvider(provider)
                .clientConfiguration(config)
                .build();
        try {
            ossClient.putObject(bucket, objectName, new ByteArrayInputStream(content));
        } finally {
            ossClient.shutdown();
        }

        // 返回图片网址
        return "https://" + bucket + "." + endpoint.replace("https://", "") + "/" + objectName;
    }
}
