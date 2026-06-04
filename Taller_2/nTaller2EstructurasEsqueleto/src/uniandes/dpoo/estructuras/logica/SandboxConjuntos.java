package uniandes.dpoo.estructuras.logica;
 
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NavigableSet;
import java.util.TreeSet;
 
public class SandboxConjuntos
{
    private NavigableSet<String> arbolCadenas;
 
    public SandboxConjuntos( )
    {
        arbolCadenas = new TreeSet<String>( );
    }
 
    public List<String> getCadenasComoLista( )
    {
        List<String> lista = new ArrayList<String>();
        for (String s : arbolCadenas)
            lista.add(s);
        return lista;
    }
 
    public List<String> getCadenasComoListaInvertida( )
    {
        List<String> lista = getCadenasComoLista();
        Collections.reverse(lista);
        return lista;
    }
 
    public String getPrimera( )
    {
        if (arbolCadenas.isEmpty())
            return null;
        return arbolCadenas.first();
    }
 
    public String getUltima( )
    {
        if (arbolCadenas.isEmpty())
            return null;
        return arbolCadenas.last();
    }
 
    public Collection<String> getSiguientes( String cadena )
    {
        return arbolCadenas.tailSet(cadena, true);
    }
 
    public int getCantidadCadenas( )
    {
        return arbolCadenas.size();
    }
 
    public void agregarCadena( String cadena )
    {
        arbolCadenas.add(cadena);
    }
 
    public void eliminarCadena( String cadena )
    {
        arbolCadenas.remove(cadena);
    }
 
    public void eliminarCadenaSinMayusculasOMinusculas( String cadena )
    {
        Iterator<String> it = arbolCadenas.iterator();
        while (it.hasNext())
        {
            String actual = it.next();
            if (actual.equalsIgnoreCase(cadena))
                it.remove();
        }
    }
 
    public void eliminarPrimera( )
    {
        if (!arbolCadenas.isEmpty())
            arbolCadenas.pollFirst();
    }
 
    public void reiniciarConjuntoCadenas( List<Object> objetos )
    {
        arbolCadenas.clear();
        for (int i = 0; i < objetos.size(); i++)
            arbolCadenas.add(objetos.get(i).toString());
    }
 
    public void volverMayusculas( )
    {
        List<String> temp = new ArrayList<String>();
        for (String s : arbolCadenas)
            temp.add(s.toUpperCase());
        arbolCadenas.clear();
        for (String s : temp)
            arbolCadenas.add(s);
    }
 
    public TreeSet<String> invertirCadenas( )
    {
        TreeSet<String> invertido = new TreeSet<String>(Comparator.reverseOrder());
        for (String s : arbolCadenas)
            invertido.add(s);
        return invertido;
    }
 
    public boolean compararElementos( String[] otroArreglo )
    {
        for (int i = 0; i < otroArreglo.length; i++)
        {
            if (!arbolCadenas.contains(otroArreglo[i]))
                return false;
        }
        return true;
    }
 
}
