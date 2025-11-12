package com.eshop.eshop_api.endpoint;


import com.eshop.eshop_api.jaxb.GetSoldeRequest;
import com.eshop.eshop_api.jaxb.SoldeResponse;
import com.eshop.eshop_api.service.BanqueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class BanqueEndpoint {

    private static final String NAMESPACE_URI = "http://www.eshop-api.com/banque";

    @Autowired
    private BanqueService banqueService;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getSoldeRequest")
    @ResponsePayload
    public SoldeResponse getSolde(@RequestPayload GetSoldeRequest request) {
        SoldeResponse response = new SoldeResponse();
        response.setSolde(banqueService.getSolde(request.getTel()));
        return response;
    }
}