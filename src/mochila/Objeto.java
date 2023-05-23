package mochila;

public class Objeto
{
	public String _nombre;
	public double _peso;
	public double _beneficio;
	
	public Objeto(String nombre, double peso, double beneficio)
	{
		_nombre = nombre;
		_peso = peso;
		_beneficio = beneficio;
	}

	public String getNombre()
	{
		return _nombre;
	}

	public double getPeso()
	{
		return _peso;
	}

	public double getBeneficio()
	{
		return _beneficio;
	}
}
