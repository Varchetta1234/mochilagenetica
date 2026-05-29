package interfaz;

import java.util.Random;

import mochila.Instancia;
import mochila.Objeto;
import mochila.Observador;
import mochila.Poblacion;

public class MainClass
{
	public static void main(String[] args)
	{
		Instancia instancia = aleatoria(200);//200 objetos
		Poblacion poblacion = new Poblacion(instancia);
		Observador observador = new ObservadorPorConsola(poblacion);
		Observador observadorVisual = new ObservadorVisual(poblacion);

		poblacion.registrarObservador(observador);
		poblacion.registrarObservador(observadorVisual);
		poblacion.simular();
	}

	private static Instancia aleatoria(int n)
	{
		//la secuencia de pesos y beneficios generada por
		//random.nextInt(10) + 1 será exactamente la misma
		//y en el mismo orden.
		Random random = new Random(0);//SEMILLA
		//SE PUEDE PENSAR LA SEMILLA COMO UNA LISTA DE VALORES
		//QUE SIEMPRE ESTAN DEFINIDOS TIENEN EL X0=0 Y SE USA LA
		//FORMULA DE X_{n+1} = (a * X_n + c) mod(m)
		//Teorema de Hull-Dobell PARA PASAR POR TODOS LOS RESTOS
		//FORMULA DE X_{n+1} = ($25214903917$ * X_n + 11) mod(2^{48})
		Instancia instancia = new Instancia();
		instancia.setPeso(100);//100 kg de peso maximo
		
		for(int i=0; i<n; ++i)//Para cada objeto
		{
			int peso = random.nextInt(10) + 1;//asigno un peso 1 a 10
			int benef = random.nextInt(10) + 1;//asigno un ben 1 a 10

			instancia.addObjeto(new Objeto("Obj" + i, peso, benef));
		}
		return instancia;
	}
}
