package uniandes.dpoo.swing.interfaz.principal;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.JFrame;
import uniandes.dpoo.swing.interfaz.agregar.VentanaAgregarRestaurante;
import uniandes.dpoo.swing.interfaz.mapa.VentanaMapa;
import uniandes.dpoo.swing.mundo.Diario;
import uniandes.dpoo.swing.mundo.Restaurante;
@SuppressWarnings("serial")
public class VentanaPrincipal extends JFrame
{
    private Diario mundo;
    private PanelBotones pBotones;
    private PanelDetallesRestaurante pDetalles;
    private PanelLista pLista;
    private VentanaMapa ventanaMapa;
    private VentanaAgregarRestaurante ventanaAgregar;
    public VentanaPrincipal( Diario elDiario )
    {
        this.mundo = elDiario;
        setLayout( new BorderLayout( ) );
        pBotones = new PanelBotones( this );
        add( pBotones, BorderLayout.NORTH );
        pLista = new PanelLista( this );
        add( pLista );
        pDetalles = new PanelDetallesRestaurante( );
        add( pDetalles, BorderLayout.SOUTH );
        actualizarRestaurantes( );
        setTitle( "Restaurantes" );
        setDefaultCloseOperation( EXIT_ON_CLOSE );
        setSize( 400, 600 );
        setLocationRelativeTo( null );
        setVisible( true );
    }
    public void mostrarVetanaNuevoRestaurante( )
    {
        if( ventanaAgregar == null || !ventanaAgregar.isVisible( ) )
        {
            ventanaAgregar = new VentanaAgregarRestaurante( this );
            ventanaAgregar.setVisible( true );
        }
    }
    public void mostrarVentanaMapa( )
    {
        if( ventanaMapa == null || !ventanaMapa.isVisible( ) )
        {
            ventanaMapa = new VentanaMapa( this, getRestaurantes( true ) );
            ventanaMapa.setVisible( true );
        }
    }
    public void agregarRestaurante( String nombre, int calificacion, int x, int y, boolean visitado )
    {
        Restaurante nuevo = new Restaurante( nombre, calificacion, x, y, visitado );
        mundo.agregarRestaurante( nuevo );
        actualizarRestaurantes( );
    }
    public List<Restaurante> getRestaurantes( boolean completos )
    {
        return mundo.getRestaurantes( completos );
    }
    private void actualizarRestaurantes( )
    {
        List<Restaurante> todos = this.mundo.getRestaurantes( true );
        pLista.actualizarRestaurantes( todos );
    }
    public void cambiarRestauranteSeleccionado( Restaurante seleccionado )
    {
        pDetalles.actualizarRestaurante( seleccionado );
    }
    public static void main( String[] args )
    {
        Diario elDiario = new Diario( );
        elDiario.agregarRestaurante( new Restaurante( "Andrés Carne de Res", 5, 100, 100, true ) );
        elDiario.agregarRestaurante( new Restaurante( "Crepes & Waffles", 4, 150, 200, true ) );
        elDiario.agregarRestaurante( new Restaurante( "El Corral", 4, 250, 150, false ) );
        elDiario.agregarRestaurante( new Restaurante( "Frisby", 3, 200, 300, false ) );
        elDiario.agregarRestaurante( new Restaurante( "Kokoriko", 3, 300, 250, true ) );
        new VentanaPrincipal( elDiario );
    }
}