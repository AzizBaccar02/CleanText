package tn.isetmed.cleantext.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ToxicResponse {

    private boolean clean;

    @JsonProperty("probability_toxic")
    private double probabilityToxic;

    public  boolean isClean() {
        return clean;
    }
    public void setClean(boolean clean) {
        this.clean = clean;
    }

    public double getProbabilityToxic() {
        return probabilityToxic;
    }

    public void setProbabilityToxic(double probabilityToxic) {
        this.probabilityToxic = probabilityToxic;
    }
}
