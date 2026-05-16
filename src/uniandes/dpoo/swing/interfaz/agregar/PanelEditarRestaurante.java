package uniandes.dpoo.swing.interfaz.agregar;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
@SuppressWarnings("serial")
public class PanelEditarRestaurante extends JPanel
{
    private JTextField txtNombre;
    private JComboBox<String> cbbCalificacion;
    private JComboBox<String> cbbVisitado;
    public PanelEditarRestaurante( )
    {
        JLabel labNombre = new JLabel( "Nombre: " );
        txtNombre = new JTextField( );
        JLabel labCalificacion = new JLabel( "Calificación: " );
        cbbCalificacion = new JComboBox<>( new String[]{ "1", "2", "3", "4", "5" } );
        JLabel labVisitado = new JLabel( "Visitado: " );
        cbbVisitado = new JComboBox<>( new String[]{ "Sí", "No" } );
        setLayout( new GridLayout( 3, 2 ) );
        add( labNombre );
        add( txtNombre );
        add( labCalificacion );
        add( cbbCalificacion );
        add( labVisitado );
        add( cbbVisitado );
    }
    public boolean getVisitado( )
    {
        return "Sí".equals( cbbVisitado.getSelectedItem( ) );
    }
    public int getCalificacion( )
    {
        String calif = ( String )cbbCalificacion.getSelectedItem( );
        return Integer.parseInt( calif );
    }
    public String getNombre( )
    {
        return txtNombre.getText( );
    }
}