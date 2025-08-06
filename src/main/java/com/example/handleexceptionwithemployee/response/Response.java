package com.example.handleexceptionwithemployee.response;

import java.util.List;

public class Response {

  private String message;
  private List<Object> body;
  private Boolean status;

  public Response(String message, List<Object> body, Boolean status) {
    this.message = message;
    this.body = body;
    this.status = status;
  }

  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public List<Object> getBody() {
    return body;
  }

  public void setBody(List<Object> body) {
    this.body = body;
  }

  public Boolean getStatus() {
    return status;
  }

  public void setStatus(Boolean status) {
    this.status = status;
  }
}
