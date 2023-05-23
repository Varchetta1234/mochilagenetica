package mochila;

public class Individuo
{
	private boolean[] _bits;
	private Instancia _instancia;

	// El generador de números pseudoaleatorios para todos los individuos
	private static Generador _generador;
	
	// Setter para el generador de números pseudoaleatorios
	public static void setGenerador(Generador random)
	{
		_generador = random;
	}

	// Factory para construir un individuo aleatorio
	public static Individuo aleatorio(Instancia instancia)
	{
		Individuo ret = new Individuo(instancia);
		
		for(int i=0; i<instancia.cantidad(); ++i)
			ret.set(i, _generador.nextBoolean());
		
		return ret;
	}
	
	// Factory para construir un individuo vacío
	private static Individuo vacio(Instancia instancia)
	{
		return new Individuo(instancia);
	}
	
	// Factory para construir un individuo con los bits especificados
	static Individuo prefijado(Instancia instancia, String bits)
	{
		// CÃ³digo defensivo
		if( bits != null && bits.length() != instancia.cantidad() )
			throw new IllegalArgumentException("El string de bits es incorrecto! bits = " + bits);
		
		Individuo ret = Individuo.vacio(instancia);
		
		for(int i=0; i<instancia.cantidad(); ++i)
			ret.set(i, bits.charAt(i) == '1');
		
		return ret;
	}
	
	// El constructor es privado para forzar el uso de los factories
	private Individuo(Instancia instancia)
	{
		if( _generador == null )
			throw new IllegalArgumentException("Individuo no tiene un generador!");
		
		_bits = new boolean[instancia.cantidad()];
		_instancia = instancia;
	}

	public void mutar()
	{
		int i = _generador.nextInt(_instancia.cantidad());
		_bits[i] = !_bits[i];
	}
	
	public Individuo[] combinar(Individuo that)
	{
		int k = _generador.nextInt(_instancia.cantidad());
		
		Individuo hijo1 = Individuo.vacio(_instancia);
		Individuo hijo2 = Individuo.vacio(_instancia);
		
		for(int i=0; i<k; ++i)
		{
			hijo1.set(i, this.get(i));
			hijo2.set(i, that.get(i));
		}

		for(int i=k; i<_instancia.cantidad(); ++i)
		{
			hijo1.set(i, that.get(i));
			hijo2.set(i, this.get(i));
		}
		
		return new Individuo[] { hijo1, hijo2 };
	}
	
	boolean get(int i)
	{
		return _bits[i];
	}
	
	void set(int i, boolean nuevo)
	{
		_bits[i] = nuevo;
	}
	
	public double fitness()
	{
		if( peso() <= _instancia.getPeso() )
			return beneficio();
		else
			return _instancia.getPeso() - peso();
	}
	
	public double beneficio()
	{
		double ret = 0;
		for(int i=0; i<_instancia.cantidad(); ++i) if( get(i) == true )
			ret += _instancia.getBeneficio(i);
		
		return ret;
	}
	
	public double peso()
	{
		double ret = 0;
		for(int i=0; i<_instancia.cantidad(); ++i) if( get(i) == true )
			ret += _instancia.getPeso(i);
		
		return ret;
	}
}