package com.klef.fsad.exam;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "transport")
public class Transport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transport_id")
    private int transportId;

    @Column(name = "transport_name", nullable = false, length = 100)
    private String transportName;

    @Column(name = "transport_date")
    private LocalDate transportDate;

    @Column(name = "transport_status", length = 50)
    private String transportStatus;

    @Column(name = "transport_type", length = 50)
    private String transportType;

    @Column(name = "source_location", length = 100)
    private String sourceLocation;

    @Column(name = "destination_location", length = 100)
    private String destinationLocation;

    @Column(name = "fare")
    private double fare;

    // ------------------- Constructors -------------------

    public Transport() {
    }

    public Transport(String transportName, LocalDate transportDate, String transportStatus,
                     String transportType, String sourceLocation,
                     String destinationLocation, double fare) {
        this.transportName       = transportName;
        this.transportDate       = transportDate;
        this.transportStatus     = transportStatus;
        this.transportType       = transportType;
        this.sourceLocation      = sourceLocation;
        this.destinationLocation = destinationLocation;
        this.fare                = fare;
    }

    // ------------------- Getters & Setters -------------------

    public int getTransportId()                        { return transportId; }
    public void setTransportId(int transportId)        { this.transportId = transportId; }

    public String getTransportName()                   { return transportName; }
    public void setTransportName(String transportName) { this.transportName = transportName; }

    public LocalDate getTransportDate()                { return transportDate; }
    public void setTransportDate(LocalDate transportDate) { this.transportDate = transportDate; }

    public String getTransportStatus()                 { return transportStatus; }
    public void setTransportStatus(String transportStatus) { this.transportStatus = transportStatus; }

    public String getTransportType()                   { return transportType; }
    public void setTransportType(String transportType) { this.transportType = transportType; }

    public String getSourceLocation()                  { return sourceLocation; }
    public void setSourceLocation(String sourceLocation) { this.sourceLocation = sourceLocation; }

    public String getDestinationLocation()             { return destinationLocation; }
    public void setDestinationLocation(String destinationLocation) { this.destinationLocation = destinationLocation; }

    public double getFare()                            { return fare; }
    public void setFare(double fare)                   { this.fare = fare; }

    // ------------------- toString -------------------

    @Override
    public String toString() {
        return "--------------------------------------------\n" +
               "  Transport ID    : " + transportId          + "\n" +
               "  Name            : " + transportName        + "\n" +
               "  Date            : " + transportDate        + "\n" +
               "  Status          : " + transportStatus      + "\n" +
               "  Type            : " + transportType        + "\n" +
               "  Source          : " + sourceLocation       + "\n" +
               "  Destination     : " + destinationLocation  + "\n" +
               "  Fare (Rs.)      : " + fare                 + "\n" +
               "--------------------------------------------";
    }
}
