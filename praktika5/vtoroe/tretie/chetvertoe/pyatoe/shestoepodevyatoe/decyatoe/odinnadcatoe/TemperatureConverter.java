package praktika5.vtoroe.tretie.chetvertoe.pyatoe.shestoepodevyatoe.decyatoe.odinnadcatoe;

public class TemperatureConverter implements Convertable {
    private double celsius;

    public TemperatureConverter(double celsius) {
        this.celsius = celsius;
    }

    public double toKelvin() {
        return celsius + 273.15; // Формула: K = °C + 273.15
    }

    public double toFahrenheit() {
        return (celsius * 9/5) + 32; // Формула: °F = (°C × 9/5) + 32
    }

    @Override
    public double convert() {
        // Возвращаем Кельвин как пример, можно изменить на Фаренгейт при необходимости
        return toKelvin();
    }

    @Override
    public String toString() {
        return String.format("Цельсий: %.2f, Кельвин: %.2f, Фаренгейт: %.2f",
                celsius, toKelvin(), toFahrenheit());
    }
}

