package uniandes.dpoo.estructuras.logica;
 
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
 
public class SandboxListas
{
    private List<Integer> listaEnteros;
    private List<String> listaCadenas;
 
    public SandboxListas( )
    {
        listaEnteros = new ArrayList<Integer>( );
        listaCadenas = new LinkedList<String>( );
    }
 
    public List<Integer> getCopiaEnteros( )
    {
        List<Integer> copia = new ArrayList<Integer>();
        for (int i = 0; i < listaEnteros.size(); i++)
            copia.add(listaEnteros.get(i));
        return copia;
    }
 
    public List<String> getCopiaCadenas( )
    {
        List<String> copia = new LinkedList<String>();
        for (String s : listaCadenas)
            copia.add(s);
        return copia;
    }
 
    public int[] getEnterosComoArreglo( )
    {
        int[] arreglo = new int[listaEnteros.size()];
        for (int i = 0; i < listaEnteros.size(); i++)
            arreglo[i] = listaEnteros.get(i);
        return arreglo;
    }
 
    public int getCantidadEnteros( )
    {
        return listaEnteros.size();
    }
 
    public int getCantidadCadenas( )
    {
        return listaCadenas.size();
    }
 
    public void agregarEntero( int entero )
    {
        listaEnteros.add(entero);
    }
 
    public void agregarCadena( String cadena )
    {
        listaCadenas.add(cadena);
    }
 
    public void eliminarEntero( int valor )
    {
        Iterator<Integer> it = listaEnteros.iterator();
        while (it.hasNext())
        {
            int actual = it.next();
            if (actual == valor)
                it.remove();
        }
    }
 
    public void eliminarCadena( String cadena )
    {
        Iterator<String> it = listaCadenas.iterator();
        while (it.hasNext())
        {
            String actual = it.next();
            if (actual.equalsIgnoreCase(cadena))
                it.remove();
        }
    }
 
    public void insertarEntero( int entero, int posicion )
    {
        if (posicion < 0)
            posicion = 0;
        else if (posicion > listaEnteros.size())
            posicion = listaEnteros.size();
 
        listaEnteros.add(posicion, entero);
    }
 
    public void eliminarEnteroPorPosicion( int posicion )
    {
        if (posicion < 0 || posicion >= listaEnteros.size())
            return;
        listaEnteros.remove(posicion);
    }
 
    public void reiniciarArregloEnteros( double[] valores )
    {
        listaEnteros.clear();
        for (int i = 0; i < valores.length; i++)
        {
            listaEnteros.add((int) valores[i]);
        }
    }
 
    public void reiniciarArregloCadenas( List<Object> objetos )
    {
        listaCadenas.clear();
        for (Object o : objetos)
            listaCadenas.add(o.toString());
    }
 
    public void volverPositivos( )
    {
        for (int i = 0; i < listaEnteros.size(); i++)
        {
            if (listaEnteros.get(i) < 0)
                listaEnteros.set(i, listaEnteros.get(i) * -1);
        }
    }
 
    public void organizarEnteros( )
    {
        Collections.sort(listaEnteros, Collections.reverseOrder());
    }
 
    public void organizarCadenas( )
    {
        Collections.sort(listaCadenas);
    }
 
    public int contarApariciones( int valor )
    {
        int count = 0;
        for (int i = 0; i < listaEnteros.size(); i++)
        {
            if (listaEnteros.get(i) == valor)
                count++;
        }
        return count;
    }
 
    public int contarApariciones( String cadena )
    {
        int count = 0;
        for (String s : listaCadenas)
        {
            if (s.equalsIgnoreCase(cadena))
                count++;
        }
        return count;
    }
 
    public int contarEnterosRepetidos( )
    {
        int repetidos = 0;
        List<Integer> yaRevisados = new ArrayList<Integer>();
        for (Integer val : listaEnteros)
        {
            if (!yaRevisados.contains(val))
            {
                yaRevisados.add(val);
                if (contarApariciones(val) > 1)
                    repetidos++;
            }
        }
        return repetidos;
    }
 
    public boolean compararArregloEnteros( int[] otroArreglo )
    {
        if (listaEnteros.size() != otroArreglo.length)
            return false;
 
        for (int i = 0; i < otroArreglo.length; i++)
        {
            if (listaEnteros.get(i) != otroArreglo[i])
                return false;
        }
        return true;
    }
 
    public void generarEnteros( int cantidad, int minimo, int maximo )
    {
        listaEnteros.clear();
        for (int i = 0; i < cantidad; i++)
        {
            int valor = minimo + (int)(Math.random() * (maximo - minimo + 1));
            listaEnteros.add(valor);
        }
    }
 
}
