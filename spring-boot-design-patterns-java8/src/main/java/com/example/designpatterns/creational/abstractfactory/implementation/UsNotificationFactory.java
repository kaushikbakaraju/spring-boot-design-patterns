package com.example.designpatterns.creational.abstractfactory.implementation;

public class UsNotificationFactory implements RegionalNotificationFactory {

    @Override
    public NotificationComponent createEmailComponent() {
        return new UsEmailComponent();
    }

    @Override
    public NotificationComponent createSmsComponent() {
        return new UsSmsComponent();
    }

    @Override
    public String getRegion() { return "US"; }

    static class UsEmailComponent implements NotificationComponent {
        @Override
        public String render(String message, String recipient) {
            return String.format("[US-EMAIL] To: %s | Subject: Notification | Body: %s | Footer: © 2024 Company Inc.", recipient, message);
        }
        @Override public String getComponentType() { return "EMAIL"; }
        @Override public String getRegion() { return "US"; }
    }

    static class UsSmsComponent implements NotificationComponent {
        @Override
        public String render(String message, String recipient) {
            return String.format("[US-SMS] To: %s (US +1) | Msg: %s | Carrier: T-Mobile/AT&T", recipient, message);
        }
        @Override public String getComponentType() { return "SMS"; }
        @Override public String getRegion() { return "US"; }
    }
}
