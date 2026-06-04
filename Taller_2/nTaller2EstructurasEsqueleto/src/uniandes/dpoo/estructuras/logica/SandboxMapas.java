package uniandes.dpoo.estructuras.logica;
 
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
 
public class SandboxMapas
{
    private Map<String, String> mapaCadenas;
 
    public SandboxMapas( )
    {
        mapaCadenas = new HashMap<String, String>( );
    }
 
    public List<String> getValoresComoLista( )
    {
        List<String> lista = new ArrayList<String>();
        for (String valor : mapaCadenas.values())
            lista.add(valor);
        Collections.sort(lista);
        return lista;
    }
 
    public List<String> getLlavesComoListaInvertida( )
    {
        List<String> llaves = new ArrayList<String>();
        for (String llave : mapaCadenas.keySet())
            llaves.add(llave);
        Collections.sort(llaves, Collections.reverseOrder());
        return llaves;
    }
 
    public String getPrimera( )
    {
        if (mapaCadenas.isEmpty())
            return null;
 
        // recorro todas las llaves buscando la menor
        String menor = null;
        for (String llave : mapaCadenas.keySet())
        {
            if (menor == null || llave.compareTo(menor) < 0)
                menor = llave;
        }
        return menor;
    }
 
    public String getUltima( )
    {
        if (mapaCadenas.isEmpty())
            return null;
 
        // busco el mayor entre los valores
        String mayor = null;
        for (String valor : mapaCadenas.values())
        {
            if (mayor == null || valor.compareTo(mayor) > 0)
                mayor = valor;
        }
        return mayor;
    }
 
    public Collection<String> getLlaves( )
    {
        // retorno las llaves en mayusculas
        List<String> resultado = new ArrayList<String>();
        for (String llave : mapaCadenas.keySet())
            resultado.add(llave.toUpperCase());
        return resultado;
    }
 
    public int getCantidadCadenasDiferentes( )
    {
        // uso un HashSet para no contar repetidos
        HashSet<String> diferentes = new HashSet<String>();
        for (String valor : mapaCadenas.values())
            diferentes.add(valor);
        return diferentes.size();
    }
 
    public void agregarCadena( String cadena )
    {
        // la llave es la cadena invertida
        String llave = new StringBuilder(cadena).reverse().toString();
        mapaCadenas.put(llave, cadena);
    }
 
    public void eliminarCadenaConLLave( String llave )
    {
        mapaCadenas.remove(llave);
    }
 
    public void eliminarCadenaConValor( String valor )
    {
        // no puedo buscar por valor directo, toca recorrer las entradas
        String llaveAEliminar = null;
        for (Map.Entry<String, String> entrada : mapaCadenas.entrySet())
        {
            if (entrada.getValue().equals(valor))
            {
                llaveAEliminar = entrada.getKey();
                break;
            }
        }
        if (llaveAEliminar != null)
            mapaCadenas.remove(llaveAEliminar);
    }
 
    public void reiniciarMapaCadenas( List<Object> objetos )
    {
        mapaCadenas.clear();
        for (int i = 0; i < objetos.size(); i++)
        {
            String cadena = objetos.get(i).toString();
            String llave = new StringBuilder(cadena).reverse().toString();
            mapaCadenas.put(llave, cadena);
        }
    }
 
    public void volverMayusculas( )
    {
        // creo un mapa nuevo con las llaves en mayusculas y el mismo valor
        Map<String, String> nuevo = new HashMap<String, String>();
        for (Map.Entry<String, String> entrada : mapaCadenas.entrySet())
            nuevo.put(entrada.getKey().toUpperCase(), entrada.getValue());
        mapaCadenas = nuevo;
    }
 
    public boolean compararValores( String[] otroArreglo )
    {
        Collection<String> valores = mapaCadenas.values();
        for (int i = 0; i < otroArreglo.length; i++)
        {
            if (!valores.contains(otroArreglo[i]))
                return false;
        }
        return true;
    }
 
}
