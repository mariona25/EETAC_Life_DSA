package edu.upc.dsa.domain.models;

public class Question {
    private int idQuestion; // Primer camp = Clau Primària (AUTO_INCREMENT a MariaDB)
    private String date;
    private String title;
    private String message;
    private String sender;

    public Question() {}

    public Question(String date, String title, String message, String sender) {
        this.date = date;
        this.title = title;
        this.message = message;
        this.sender = sender;
    }

    public int getIdQuestion() { return idQuestion; }
    public void setIdQuestion(int idQuestion) { this.idQuestion = idQuestion; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }

    @Override
    public String toString() {
        return "Question [idQuestion=" + idQuestion + ", date=" + date + ", title=" + title
                + ", message=" + message + ", sender=" + sender + "]";
    }
}
