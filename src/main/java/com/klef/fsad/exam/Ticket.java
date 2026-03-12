package com.klef.fsad.exam;

import javax.persistence.*;

@Entity
@Table(name="ticket")
public class Ticket
{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;

    private String name;
    private String status;
    private String date;

    public Ticket(){}

    public Ticket(String name,String status,String date)
    {
        this.name=name;
        this.status=status;
        this.date=date;
    }

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name=name;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status=status;
    }

    public String getDate()
    {
        return date;
    }

    public void setDate(String date)
    {
        this.date=date;
    }
}