public class Aereo extends Envio 
{
    public Aereo(String cod, String cli, double p, double d) 
    {
        super(cod, cli, p, d);
    }

    @Override
    public double calcularTarifa() 
    {
        return (distancia * 5000) + (peso * 4000);
    }
}