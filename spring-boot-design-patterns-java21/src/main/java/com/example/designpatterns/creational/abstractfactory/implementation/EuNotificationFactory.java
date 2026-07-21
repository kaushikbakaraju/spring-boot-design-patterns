package com.example.designpatterns.creational.abstractfactory.implementation;

public class EuNotificationFactory implements RegionalNotificationFactory {

    @Override
    public NotificationComponent createEmailComponent() {
        return new EuEmailComponent();
    }

    @Override
    public NotificationComponent createSmsComponent() {
        return new EuSmsComponent();
    }

    @Override
    public String getRegion() { return "EU"; }

    static class EuEmailComponent implements NotificationComponent {
        @Override
        public String render(String message, String recipient) {
            return String.format("[EU-EMAIL] An: %s | Betreff: Benachrichtigung | Inhalt: %s | GDPR: Daten nach 30 Tagen gelöscht", recipient, message);
        }
        @Override public String getComponentType() { return "EMAIL"; }
        @Override public String getRegion() { return "EU"; }
    }

    static class EuSmsComponent implements NotificationComponent {
        @Override
        public String render(String message, String recipient) {
            return String.format("[EU-SMS] To: %s (EU +44/+49) | Msg: %s | GDPR-compliant | Opt-out: STOP", recipient, message);
        }
        @Override public String getComponentType() { return "SMS"; }
        @Override public String getRegion() { return "EU"; }
    }
}
