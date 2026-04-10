package se.demo.memorychatai.config;

import io.milvus.client.MilvusServiceClient;
import io.milvus.param.collection.DropCollectionParam;
import io.milvus.param.collection.HasCollectionParam;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.vectorstore.milvus.MilvusVectorStore;
import org.springframework.ai.vectorstore.milvus.autoconfigure.MilvusVectorStoreProperties;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Resets the configured Milvus collection on startup so vector memory starts empty.
 */
@Configuration
public class VectorStoreStartupConfig {

    private static final Logger logger = LoggerFactory.getLogger(VectorStoreStartupConfig.class);

    @Bean
    ApplicationRunner clearMilvusVectorMemoryOnStartup(
            MilvusServiceClient milvusServiceClient,
            MilvusVectorStore milvusVectorStore,
            MilvusVectorStoreProperties milvusProperties
    ) {
        return args -> {
            String databaseName = milvusProperties.getDatabaseName();
            String collectionName = milvusProperties.getCollectionName();

            boolean collectionExists = Boolean.TRUE.equals(
                    milvusServiceClient.hasCollection(HasCollectionParam.newBuilder()
                                    .withDatabaseName(databaseName)
                                    .withCollectionName(collectionName)
                                    .build())
                            .getData());

            if (collectionExists) {
                var dropResult = milvusServiceClient.dropCollection(DropCollectionParam.newBuilder()
                        .withDatabaseName(databaseName)
                        .withCollectionName(collectionName)
                        .build());

                if (dropResult.getException() != null) {
                    throw new IllegalStateException("Failed to clear Milvus collection on startup", dropResult.getException());
                }

                logger.info("Cleared Milvus collection '{}' in database '{}'", collectionName, databaseName);
            }

            milvusVectorStore.afterPropertiesSet();
        };
    }
}
