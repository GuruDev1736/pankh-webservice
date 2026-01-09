package com.fcl.pankhwebservice.DTO;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse<T> {

    @JsonProperty("STS")
    private String STS;
    @JsonProperty("MSG")
    private String MSG;

    @JsonIgnore
    public String getSTS() {
        return STS;
    }

    @JsonIgnore
    public String getMSG() {
        return MSG;
    }
}
