package com.taotao.cloud.sys.infrastructure.configuration.grpc;

import org.springframework.context.annotation.Bean;
import org.springframework.grpc.client.GrpcChannelFactory;
import org.springframework.grpc.client.ImportGrpcClients;
import org.springframework.grpc.server.GlobalServerInterceptor;
import org.springframework.grpc.server.security.AuthenticationProcessInterceptor;
import org.springframework.grpc.server.security.GrpcSecurity;
import org.springframework.stereotype.Component;



/**
 * GrpcTest 类
 *
 * @author shuigedeng
 * @version 2022.05
 * @since 2026/1/9
 */
//方式1
@ImportGrpcClients(basePackages = "com.taotao.cloud.sys.api.grpc",target = "local")
@Component
public class GrpcConfiguration {
	//方式2
//	@Bean
//	DictGrpcServiceGrpc.DictGrpcServiceBlockingStub stub( GrpcChannelFactory channels) {
//		return DictGrpcServiceGrpc.newBlockingStub(channels.createChannel("local"));
//	}

//	@Bean
//	@GlobalServerInterceptor
//	AuthenticationProcessInterceptor jwtSecurityFilterChain( GrpcSecurity grpc) throws Exception {
//		return grpc
//			.authorizeRequests(requests ->
//				requests.allRequests().permitAll())
//			.build();
//	}
}
