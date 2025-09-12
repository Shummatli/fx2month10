package com.example.fx2month2;

class EmailDetails {
    private String subject;
    private boolean isRead;

    public EmailDetails(String subject, boolean isRead) {
        this.subject = subject;
        this.isRead = isRead;
    }

    public String getSubject() { return subject; }
    public boolean isRead() { return isRead; }

    @Override
    public String toString() {
        return String.format("Mövzu: %s, Oxunub: %s", subject, isRead ? "Bəli" : "Xeyr");
    }
}
