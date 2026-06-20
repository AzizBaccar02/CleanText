package tn.isetmed.cleantext.dto;

public class ToxicRequest {

    private String text;

    public ToxicRequest () {}

    public ToxicRequest(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
