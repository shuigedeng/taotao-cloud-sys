/*
 * Copyright (c) 2020-2030, Shuigedeng (981376577@qq.com & https://blog.taotaocloud.top/).
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.taotao.cloud.sys.interfaces.grpc.command;

import com.taotao.cloud.sys.api.grpc.DictCommandGrpcServiceGrpc;
import com.taotao.cloud.sys.api.grpc.dto.command.CreateDictGrpcCommand;
import com.taotao.cloud.sys.api.grpc.dto.response.DictGrpcResponse;
import com.taotao.cloud.sys.application.service.command.DictCommandService;
import com.taotao.cloud.sys.application.service.query.DictQueryService;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
@RequiredArgsConstructor
public class DictCommandGrpcServiceImpl extends DictCommandGrpcServiceGrpc.DictCommandGrpcServiceImplBase {

	private final DictQueryService dictQueryService;
	private final DictCommandService dictCommandService;

	@Override
	public void create(CreateDictGrpcCommand request, StreamObserver<DictGrpcResponse> responseObserver) {
		DictGrpcResponse result = DictGrpcResponse.newBuilder().setId(1L).build();
		responseObserver.onNext(result);
		responseObserver.onCompleted();
	}




}
