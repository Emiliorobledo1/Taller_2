package uniandes.dpoo.estructuras.logica;
 
import java.util.Arrays;
import java.util.HashMap;
 
public class SandboxArreglos
{
    private int[] arregloEnteros;
    private String[] arregloCadenas;
 
    public SandboxArreglos( )
    {
        arregloEnteros = new int[]{};
        arregloCadenas = new String[]{};
    }
 
    public int[] getCopiaEnteros( )
    {
        int[] copia = new int[arregloEnteros.length];
        for (int i = 0; i < arregloEnteros.length; i++)
        {
            copia[i] = arregloEnteros[i];
        }
        return copia;
    }
 
    public String[] getCopiaCadenas( )
    {
        return Arrays.copyOf(arregloCadenas, arregloCadenas.length);
    }
 
    public int getCantidadEnteros( )
    {
        return arregloEnteros.length;
    }
 
    public int getCantidadCadenas( )
    {
        return arregloCadenas.length;
    }
 
    public void agregarEntero( int entero )
    {
        int[] nuevo = new int[arregloEnteros.length + 1];
        for (int i = 0; i < arregloEnteros.length; i++)
            nuevo[i] = arregloEnteros[i];
        nuevo[nuevo.length - 1] = entero;
        arregloEnteros = nuevo;
    }
 
    public void agregarCadena( String cadena )
    {
        arregloCadenas = Arrays.copyOf(arregloCadenas, arregloCadenas.length + 1);
        arregloCadenas[arregloCadenas.length - 1] = cadena;
    }
 
    public void eliminarEntero( int valor )
    {
        int count = 0;
        for (int i = 0; i < arregloEnteros.length; i++)
        {
            if (arregloEnteros[i] != valor)
                count++;
        }
 
        int[] nuevo = new int[count];
        int pos = 0;
        for (int i = 0; i < arregloEnteros.length; i++)
        {
            if (arregloEnteros[i] != valor)
            {
                nuevo[pos] = arregloEnteros[i];
                pos++;
            }
        }
        arregloEnteros = nuevo;
    }
 
    public void eliminarCadena( String cadena )
    {
        int count = 0;
        for (String s : arregloCadenas)
        {
            if (!s.equalsIgnoreCase(cadena))
                count++;
        }
        String[] nuevo = new String[count];
        int j = 0;
        for (String s : arregloCadenas)
        {
            if (!s.equalsIgnoreCase(cadena))
            {
                nuevo[j] = s;
                j++;
            }
        }
        arregloCadenas = nuevo;
    }
 
    public void insertarEntero( int entero, int posicion )
    {
        if (posicion < 0)
            posicion = 0;
        if (posicion > arregloEnteros.length)
            posicion = arregloEnteros.length;
 
        int[] nuevo = new int[arregloEnteros.length + 1];
 
        for (int i = 0; i < posicion; i++)
            nuevo[i] = arregloEnteros[i];
 
        nuevo[posicion] = entero;
 
        for (int i = posicion; i < arregloEnteros.length; i++)
            nuevo[i + 1] = arregloEnteros[i];
 
        arregloEnteros = nuevo;
    }
 
    public void eliminarEnteroPorPosicion( int posicion )
    {
        if (posicion < 0 || posicion >= arregloEnteros.length)
            return;
 
        int[] nuevo = new int[arregloEnteros.length - 1];
        for (int i = 0, j = 0; i < arregloEnteros.length; i++)
        {
            if (i == posicion) continue;
            nuevo[j++] = arregloEnteros[i];
        }
        arregloEnteros = nuevo;
    }
 
    public void reiniciarArregloEnteros( double[] valores )
    {
        arregloEnteros = new int[valores.length];
        for (int i = 0; i < valores.length; i++)
        {
            arregloEnteros[i] = (int) valores[i];
        }
    }
 
    public void reiniciarArregloCadenas( Object[] objetos )
    {
        arregloCadenas = new String[objetos.length];
        for (int i = 0; i < objetos.length; i++)
            arregloCadenas[i] = objetos[i].toString();
    }
 
    public void volverPositivos( )
    {
        for (int i = 0; i < arregloEnteros.length; i++)
        {
            if (arregloEnteros[i] < 0)
                arregloEnteros[i] = arregloEnteros[i] * -1;
        }
    }
 
    public void organizarEnteros( )
    {
        Arrays.sort(arregloEnteros);
    }
 
    public void organizarCadenas( )
    {
        for (int i = 0; i < arregloCadenas.length - 1; i++)
        {
            for (int j = 0; j < arregloCadenas.length - 1 - i; j++)
            {
                if (arregloCadenas[j].compareTo(arregloCadenas[j + 1]) > 0)
                {
                    String temp = arregloCadenas[j];
                    arregloCadenas[j] = arregloCadenas[j + 1];
                    arregloCadenas[j + 1] = temp;
                }
            }
        }
    }
 
    public int contarApariciones( int valor )
    {
        int count = 0;
        for (int i = 0; i < arregloEnteros.length; i++)
        {
            if (arregloEnteros[i] == valor)
                count++;
        }
        return count;
    }
 
    public int contarApariciones( String cadena )
    {
        int count = 0;
        for (String s : arregloCadenas)
        {
            if (s.equalsIgnoreCase(cadena))
                count++;
        }
        return count;
    }
 
    public int[] buscarEntero( int valor )
    {
        int count = contarApariciones(valor);
        int[] posiciones = new int[count];
        int idx = 0;
        for (int i = 0; i < arregloEnteros.length; i++)
        {
            if (arregloEnteros[i] == valor)
            {
                posiciones[idx] = i;
                idx++;
            }
        }
        return posiciones;
    }
 
    public int[] calcularRangoEnteros( )
    {
        if (arregloEnteros.length == 0)
            return new int[]{};
 
        int min = arregloEnteros[0];
        int max = arregloEnteros[0];
 
        for (int i = 1; i < arregloEnteros.length; i++)
        {
            if (arregloEnteros[i] < min) min = arregloEnteros[i];
            if (arregloEnteros[i] > max) max = arregloEnteros[i];
        }
        return new int[]{min, max};
    }
 
    public HashMap<Integer, Integer> calcularHistograma( )
    {
        HashMap<Integer, Integer> histograma = new HashMap<Integer, Integer>();
        for (int i = 0; i < arregloEnteros.length; i++)
        {
            int val = arregloEnteros[i];
            if (histograma.containsKey(val))
                histograma.put(val, histograma.get(val) + 1);
            else
                histograma.put(val, 1);
        }
        return histograma;
    }
 
    public int contarEnterosRepetidos( )
    {
        HashMap<Integer, Integer> histograma = calcularHistograma();
        int repetidos = 0;
        for (int freq : histograma.values())
        {
            if (freq > 1)
                repetidos++;
        }
        return repetidos;
    }
 
    public boolean compararArregloEnteros( int[] otroArreglo )
    {
        if (arregloEnteros.length != otroArreglo.length)
            return false;
        for (int i = 0; i < arregloEnteros.length; i++)
        {
            if (arregloEnteros[i] != otroArreglo[i])
                return false;
        }
        return true;
    }
 
    public boolean mismosEnteros( int[] otroArreglo )
    {
        if (arregloEnteros.length != otroArreglo.length)
            return false;
        int[] copia1 = Arrays.copyOf(arregloEnteros, arregloEnteros.length);
        int[] copia2 = Arrays.copyOf(otroArreglo, otroArreglo.length);
        Arrays.sort(copia1);
        Arrays.sort(copia2);
 
        for (int i = 0; i < copia1.length; i++)
        {
            if (copia1[i] != copia2[i])
                return false;
        }
        return true;
    }
 
    public void generarEnteros( int cantidad, int minimo, int maximo )
    {
        arregloEnteros = new int[cantidad];
        for (int i = 0; i < cantidad; i++)
        {
            arregloEnteros[i] = minimo + (int)(Math.random() * (maximo - minimo + 1));
        }
    }
}
