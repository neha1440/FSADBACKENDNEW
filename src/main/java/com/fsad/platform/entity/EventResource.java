package com.fsad.platform.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "event_resources")
public class EventResource {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "event_id")
    private LearningEvent event;

    @Column(nullable = false, length = 180)
    private String title;

    @Column(nullable = false, length = 40)
    private String type;

    @Column(nullable = false, length = 500)
    private String link;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LearningEvent getEvent() { return event; }
    public void setEvent(LearningEvent event) { this.event = event; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }
}
