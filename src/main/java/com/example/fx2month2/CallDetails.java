package com.example.fx2month2;

// Call details class
class CallDetails {
    private int duration; // dəqiqə
    private String callResult;

    public CallDetails(int duration, String callResult) {
        this.duration = duration;
        this.callResult = callResult;
    }

    public int getDuration() { return duration; }
    public String getCallResult() { return callResult; }

    @Override
    public String toString() {
        return String.format("Müddət: %d dəq, Nəticə: %s", duration, callResult);
    }
}

// Email details class
