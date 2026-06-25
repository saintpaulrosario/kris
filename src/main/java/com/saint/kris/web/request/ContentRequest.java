package com.saint.kris.web.request;


import com.saint.kris.model.MediaRequest;
import com.saint.kris.model.Types;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Getter
@SuperBuilder
public class ContentRequest extends BaseIdentifierRequest {
    private String payload;
    private Integer rank;
    private TextRequest text;
    private List<Integer> types;
    private Integer script;
    private Integer language;
    private Integer dialect;
    private Integer root;
    private List<MediaRequest> sounds;
}
