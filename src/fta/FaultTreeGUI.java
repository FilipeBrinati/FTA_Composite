package fta;

import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.*;

class FaultTreeGUI extends JFrame {
    public FaultTreeGUI(Root root) {
        setTitle("Fault Tree - Composite (Gate separado)");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        DefaultMutableTreeNode rootNode = buildTree(root);
        JTree tree = new JTree(rootNode);
        expandAll(tree);

        JScrollPane scroll = new JScrollPane(tree);
        add(scroll, BorderLayout.CENTER);

        JLabel resultado = new JLabel("Resultado da Avaliação (root): " + root.evaluate());
        resultado.setHorizontalAlignment(SwingConstants.CENTER);
        resultado.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
        add(resultado, BorderLayout.SOUTH);
    }

    // Constrói recursivamente o DefaultMutableTreeNode.
    // Importante: Para IntermediateEvent, criamos um nó para o evento e um nó filho separado para o Gate.
    private DefaultMutableTreeNode buildTree(Event event) {
        String label = formatLabel(event);
        DefaultMutableTreeNode node = new DefaultMutableTreeNode(label);

        if (event instanceof IntermediateEvent) {
            IntermediateEvent ie = (IntermediateEvent) event;
            Gate g = ie.getGate();

            // Nó representando o Gate (separado do IntermediateEvent)
            DefaultMutableTreeNode gateNode = new DefaultMutableTreeNode(formatLabel(g));

            // filhos do gate são Events — recursão
            for (Event child : g.getChildren()) {
                gateNode.add(buildTree(child));
            }

            node.add(gateNode);
        }

        // BasicEvent não tem filhos
        return node;
    }

    // Formatadores para Event e Gate (mostram o tipo)
    private String formatLabel(Event e) {
        if (e instanceof Root) {
            return e.getName() + " [Root]";
        } else if (e instanceof IntermediateEvent) {
            return e.getName() + " [IntermediateEvent]";
        } else if (e instanceof BasicEvent) {
            BasicEvent be = (BasicEvent) e;
            return e.getName() + " [BasicEvent: " + (be.isOccurred() ? "occurred" : "not occurred") + "]";
        } else {
            return e.getName();
        }
    }

    private String formatLabel(Gate g) {
        if (g instanceof ANDGate) {
            return g.getName() + " [AND Gate]";
        } else if (g instanceof ORGate) {
            return g.getName() + " [OR Gate]";
        } else {
            return g.getName() + " [Gate]";
        }
    }

    // Expande todos os nós (apenas para visualização inicial)
    private void expandAll(JTree tree) {
        for (int i = 0; i < tree.getRowCount(); i++) {
            tree.expandRow(i);
        }
    }
}