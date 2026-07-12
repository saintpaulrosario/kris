package com.saint.kris.web.request;

import lombok.Data;

@Data
public class KeyValuePair {
    private int rank;
    private int ordinal;
    private int row;
    private int root;
    private int text;
    private Reference reference;
}
