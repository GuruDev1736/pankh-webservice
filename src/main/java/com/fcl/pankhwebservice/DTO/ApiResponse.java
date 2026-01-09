package com.fcl.pankhwebservice.DTO;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {

    @JsonProperty("STS")
    private String STS;

    @JsonProperty("MSG")
    private String MSG;

    @JsonProperty("CONTENT")
    private T CONTENT;

    // Add explicit getters with @JsonIgnore to prevent duplication
    @JsonIgnore
    public String getSTS() {
        return STS;
    }

    @JsonIgnore
    public String getMSG() {
        return MSG;
    }

    @JsonIgnore
    public T getCONTENT() {
        return CONTENT;
    }
}
