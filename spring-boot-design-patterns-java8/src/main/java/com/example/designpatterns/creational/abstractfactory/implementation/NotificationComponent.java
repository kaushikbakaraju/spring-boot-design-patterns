package com.example.designpatterns.creational.abstractfactory.implementation;

public interface NotificationComponent {
    String render(String message, String recipient);
    String getComponentType();
    String getRegion();
}
