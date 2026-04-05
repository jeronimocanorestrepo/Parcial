public class Terrestre extends Envio 
{
    public Terrestre(String cod, String cli, double p, double d) 
    {
        super(cod, cli, p, d);
    }

    @Override
    public double calcularTarifa() 
    {
        return (distancia * 1500) + (peso * 2000);
    }
}