/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package produto;

import com.formdev.flatlaf.FlatDarculaLaf;
import java.awt.Color;
import javax.swing.UIManager;
import view.Tela;
import java.awt.Color;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 *
 * @author 1036603
 */
public class Produto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here


            // TODO code application logic here 
 // Ativa o tema moderno FlatLaf (claro).
// Deve vir ANTES de criar a tela
FlatDarculaLaf.setup();
//FlatDarkLaf.setup();
//FlatLightLaf.setup();
// Cantos arredondados em botões,
// campos de texto e componentes em geral
UIManager.put("Button.arc", 12);
UIManager.put("Component.arc", 12);
UIManager.put("TextComponent.arc", 12);
// Cor de destaque (foco, seleção): azul SENAC
UIManager.put("Component.focusColor", new Color(0, 76, 148));
// Tabela: linhas mais altas e cabeçalho azul com texto branco
UIManager.put("Table.rowHeight", 28);
UIManager.put("TableHeader.background", new Color(0, 76, 148));
UIManager.put("TableHeader.foreground", Color.GRAY);
UIManager.put("Table.selectionBackground", new Color(214, 230, 245));
UIManager.put("Table.selectionForeground", Color.BLACK);
// TODO code application logic here

        

   Tela tela = new Tela();
tela.setVisible(true);
    }

}
