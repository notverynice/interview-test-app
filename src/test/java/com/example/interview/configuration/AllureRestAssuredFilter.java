package com.example.interview.configuration;

import com.example.interview.util.AllureUtils;
import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AllureRestAssuredFilter implements Filter {
    protected static final Logger log = LoggerFactory.getLogger(AllureRestAssuredFilter.class);

    @Override
    public Response filter(
            FilterableRequestSpecification requestSpec,
            FilterableResponseSpecification responseSpec,
            FilterContext ctx
    ) {
        String requestInfo = requestSpec.getMethod() + " " + requestSpec.getURI();

        if (requestSpec.getBody() != null) {
            log.info("Request body: {}", requestSpec.getBody().toString());
            AllureUtils.attachJson("Request body", requestSpec.getBody().toString());
        }

        log.info("Request: {}", requestInfo);
        AllureUtils.attachText("Request", requestInfo);

        Response response = ctx.next(requestSpec, responseSpec);

        log.info("Response: {}", response.asPrettyString());
        AllureUtils.attachJson("Response", response.asPrettyString());

        return response;
    }
}
