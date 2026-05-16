package uniandes.dpoo.swing.interfaz.agregar;
import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import uniandes.dpoo.swing.interfaz.principal.VentanaPrincipal;
@SuppressWarnings("serial")
public class VentanaAgregarRestaurante extends JFrame
{
    private PanelEditarRestaurante panelDetalles;
    private PanelBotonesAgregar panelBotones;
    private PanelMapaAgregar panelMapa;
    private VentanaPrincipal ventanaPrincipal;
    public VentanaAgregarRestaurante( VentanaPrincipal principal )
    {
        this.ventanaPrincipal = principal;
        setLayout( new BorderLayout( ) );
        panelMapa = new PanelMapaAgregar( );
        add( panelMapa, BorderLayout.CENTER );
        JPanel panelSur = new JPanel( );
        panelSur.setLayout( new BorderLayout( ) );
        panelDetalles = new PanelEditarRestaurante( );
        panelSur.add( panelDetalles, BorderLayout.CENTER );
        panelBotones = new PanelBotonesAgregar( this );
        panelSur.add( panelBotones, BorderLayout.SOUTH );
        add( panelSur, BorderLayout.SOUTH );
        pack( );
        setLocationRelativeTo( null );
        setDefaultCloseOperation( DISPOSE_ON_CLOSE );
        setResizable( false );
    }
    public void agregarRestaurante( )
    {
        String nombre = panelDetalles.getNombre( );
        if( nombre == null || nombre.trim( ).isEmpty( ) )
        {
            javax.swing.JOptionPane.showMessageDialog( this, "El nombre del restaurante no puede estar vacío.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE );
            return;
        }
        int calificacion = panelDetalles.getCalificacion( );
        boolean visitado = panelDetalles.getVisitado( );
        int[] coordenadas = panelMapa.getCoordenadas( );
        ventanaPrincipal.agregarRestaurante( nombre, calificacion, coordenadas[ 0 ], coordenadas[ 1 ], visitado );
        dispose( );
    }
    public void cerrarVentana( )
    {
        dispose( );
    }
}