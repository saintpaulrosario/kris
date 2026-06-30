package com.saint.kris.dto;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.saint.kris.entity.BaseAudit;
import com.saint.kris.entity.BaseIdentifier;
import com.saint.kris.entity.Text;
import lombok.Data;

import java.util.List;

@Data
public class WordDto extends BaseIdentifier {
    private List<BaseIdentifier> images;
    private List<BaseIdentifier> contents;
    private List<BaseIdentifier> roots;
    private List<BaseIdentifier> texts;
}
