package com.saint.kris.web.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saint.kris.converter.NumericalConverter;
import com.saint.kris.model.NumberSystem;
import com.saint.kris.model.WordModel;
import com.saint.kris.web.request.ColumRequest;
import com.saint.kris.web.request.DocumentRequest;
import com.saint.kris.web.response.ApiResult;
import com.saint.kris.web.response.IdentifierResponse;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;

public  abstract class ContentApi<U,V> extends BaseApi {


    public ContentApi(NumericalConverter numericalConverter, ObjectMapper objectMapper) {
        super(numericalConverter, objectMapper);
    }

    public abstract ResponseEntity<ApiResult<V>> retrieveByIdentifier(
            @PathVariable UUID identifier
    );

    public  abstract ResponseEntity<ApiResult<Collection<IdentifierResponse>>> add(DocumentRequest documentRequest);


    public Collection<WordModel> getModels(DocumentRequest request){
        Sheet sheet = getByName(request.getSheet().getName(), request.getScript(), request.getVersion());
        Collection<WordModel> results = new ArrayList<>();
        ColumRequest columns = request.getSheet();
        Map<String,Integer> conversion = null;
        NumberSystem system = null;
        if(!ObjectUtils.isEmpty(request.getConverter())){
            conversion = getNumericalConverter().convert(request.getConverter());
            system = request.getConverter().getNumberSystem();
        }
        for(Row row : sheet){
            if(!isRowEmpty(row)){
                Integer rowNum = getNumeric(row, columns.getWord().getRow(),conversion,system);
                Integer ordinal = getNumeric(row, columns.getWord().getOrdinal(),conversion,system);
                Integer rank = getNumeric(row, columns.getWord().getRank(),conversion,system);
                Integer script = getNumeric(row, columns.getScript().getOrdinal(),conversion,system);
                Integer language = getNumeric(row, columns.getLanguage().getOrdinal(),conversion,system);
                Integer dialect = getNumeric(row, columns.getDialect().getOrdinal(),conversion,system);

                WordModel model = WordModel.builder()
                        .row(rowNum)
                        .ordinal(ordinal)
                        .rank(rank)
                        .script(script)
                        .dialect(dialect)
                        .language(language)
                        .build();
                results.add(model);
            }
        }
        return results;
    }
}
