package mochila;

import java.util.ArrayList;

public class Instancia
{
	public ArrayList<Objeto> _objetos;
	public double _pesoMaximo;
	
	public Instancia()
	{
		_objetos = new ArrayList<Objeto>();
	}
	
	public void setPeso(double peso)
	{
		_pesoMaximo = peso;
	}
	
	public double getPeso()
	{
		return _pesoMaximo;
	}
	
	public void addObjeto(Objeto obj)
	{
		_objetos.add(obj);
	}

	public int cantidad()
	{
		return _objetos.size();
	}

	public double getBeneficio(int i)
	{
		return _objetos.get(i).getBeneficio();
	}

	public double getPeso(int i)
	{
		return _objetos.get(i).getPeso();
	}
}
