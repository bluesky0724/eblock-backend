package com.eblock.challenge.graphql;

import graphql.ErrorClassification;
import graphql.GraphQLError;
import graphql.language.SourceLocation;
import lombok.RequiredArgsConstructor;

import java.util.List;

import static graphql.ErrorType.DataFetchingException;

@RequiredArgsConstructor
public class InputError implements GraphQLError {

    private final String message;

    @Override
    public String getMessage() {
        return message;
    }

    @Override
    public List<SourceLocation> getLocations() {
        return null;
    }

    @Override
    public ErrorClassification getErrorType() {
        return DataFetchingException;
    }
}
