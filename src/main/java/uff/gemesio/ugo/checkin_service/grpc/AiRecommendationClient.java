package uff.gemesio.ugo.checkin_service.grpc;

import java.time.Instant;

import javax.annotation.PreDestroy;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import uff.gemesio.ugo.ai_service.grpc.AiRecommendationProto.CheckinRecommendationRequest;
import uff.gemesio.ugo.ai_service.grpc.AiRecommendationProto.RecommendationResponse;
import uff.gemesio.ugo.ai_service.grpc.AiRecommendationServiceGrpc;

@Component
public class AiRecommendationClient {

    private final ManagedChannel channel;
    private final AiRecommendationServiceGrpc.AiRecommendationServiceBlockingStub stub;

    public AiRecommendationClient(@Value("${grpc.ai.host:ai-service}") String host,
                                  @Value("${grpc.ai.port:9091}") int port) {
        this.channel = ManagedChannelBuilder.forAddress(host, port)
                .usePlaintext()
                .build();
        this.stub = AiRecommendationServiceGrpc.newBlockingStub(channel);
    }

    public String recommend(String userId, String location, Instant checkinTime) {
        CheckinRecommendationRequest request = CheckinRecommendationRequest.newBuilder()
                .setUserId(userId)
                .setLocation(location)
                .setCheckinTime(checkinTime.toString())
                .build();

        RecommendationResponse response = stub.getRecommendation(request);
        return response.getRecommendation();
    }

    @PreDestroy
    public void shutdown() {
        if (channel != null && !channel.isShutdown()) {
            channel.shutdownNow();
        }
    }
}
