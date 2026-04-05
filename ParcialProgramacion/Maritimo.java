public class Maritimo extends Envio 
{
    public Maritimo(String cod, String cli, double p, double d) 
    {
        super(cod, cli, p, d);
    }

    @Override
    public double calcularTarifa() 
    {
        return (distancia * 800) + (peso * 1000);
    }
}