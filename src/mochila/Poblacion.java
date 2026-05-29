package mochila;

import java.util.ArrayList;
import java.util.Collections;

public class Poblacion
{
	private ArrayList<Individuo> _individuos;
	private Instancia _instancia;
	
	// Parametros de la poblacion, 319 al parecer es el beneficio optima (ver)
	private int c = 5;
	private int _tamanio = 1000*c;
	private int _mutadosPorIteracion = 100*c;      //10%
	private int _combinacionesPorIteracion = 200*c;//20%-- 1400
	private int _eliminadosPorIteracion = 600*c;   //
	private int _maxIteraciones = 2000;			 //unico criterio de parada
	
	//Estadisticas
	private int _iteracion;
	
	// Generador de numeros aleatorios
	private Generador _generador = new GeneradorRandom();
	
	// Observadores registrados
	private ArrayList<Observador> _observadores;

	
	// Constructor
	public Poblacion(Instancia instancia)
	{
		_instancia = instancia;
		_observadores = new ArrayList<Observador>();
	}
	
	// La poblacion implementa Subject del pattern Observer
	public void registrarObservador(Observador observador)
	{
		_observadores.add(observador);
	}

	// Ejecuta la simulaci�n
	public Individuo simular()
	{
		_iteracion = 0;
		generarAleatoriamente();
		
		while( satisfactoria() == false )
		{
			mutarAlgunos();
			recombinarAlgunos();
			eliminarPeores();
			completarConAleatorios();
			notificarObservadores();
			_iteracion++;
		}
		
		return mejorIndividuo();		
	}

	// Pasos de cada iteracion de la simulaci�n
	private void generarAleatoriamente()
	{
		Individuo.setGenerador(_generador);
		_individuos = new ArrayList<Individuo>(2*_tamanio);
		
		for(int i=0; i<_tamanio; ++i)
			_individuos.add( Individuo.aleatorio(_instancia) );
	}
	
	private boolean satisfactoria()
	{
		return iteracion() == _maxIteraciones;
	}
	
	private void mutarAlgunos()
	{
		for(int i=0; i<_mutadosPorIteracion; ++i)
			individuoAleatorio().mutar();
	}
	private void recombinarAlgunos()
	{
		for(int i=0; i<_combinacionesPorIteracion; ++i)
		{
			Individuo padre1 = individuoAleatorio();
			Individuo padre2 = individuoAleatorio();
		
			for(Individuo hijo: padre1.combinar(padre2))
				_individuos.add(hijo);
		}
	}
	private Individuo individuoAleatorio()
	{
		int i = _generador.nextInt( _individuos.size() );
		return _individuos.get(i);
	}
	private void eliminarPeores()
	{
		ordenar();
		for(int i=0; i<_eliminadosPorIteracion; ++i)
			_individuos.remove( _individuos.size()-1 );
	}
	private void completarConAleatorios()
	{
		while( _individuos.size() < _tamanio )
			_individuos.add( Individuo.aleatorio(_instancia) );
	}

	// Notificaci�n a los observadores
	private void notificarObservadores()
	{
		for(Observador observador: _observadores)
			observador.notificar();
	}

	// Para ser llamados desde los observadores
	public Individuo mejorIndividuo()
	{
		ordenar();
		return _individuos.get(0);
	}
	public Individuo peorIndividuo()
	{
		ordenar();
		return _individuos.get( _individuos.size()-1 );
	}
	public double fitnessPromedio()
	{		
		double ret = 0;
		for(Individuo individuo: _individuos)
			ret += individuo.fitness();
		
		return ret / _individuos.size();
	}

	// Ordenamos de mayor a menor fitness
	private void ordenar()
	{
		Collections.sort(_individuos, (i,j) -> (int) (j.fitness() - i.fitness()));
	}

	public int iteracion() 
	{
		return _iteracion;
	}
}
