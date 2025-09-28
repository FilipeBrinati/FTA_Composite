package fta;

import javax.swing.SwingUtilities;

public class Application {
	public static void main(String[] args) {
        // ----- Audit Object Failure branch -----
        BasicEvent objUnattainable = new BasicEvent("Objective Unattainable", false);
        BasicEvent objIncorrect = new BasicEvent("Objective Incorrect", false);

        // Objective Unidentified -> OR -> Ambiguous | Obsolete
        Gate unidentifiedGate = new ORGate("Objective Unidentified Gate");
        IntermediateEvent unidentifiedIE = new IntermediateEvent("Objective Unidentified", unidentifiedGate);
        unidentifiedGate.addChild(new BasicEvent("Objective Ambiguous", true));
        unidentifiedGate.addChild(new BasicEvent("Objective Obsolete", false));

        Gate objectFailureGate = new ANDGate("Audit Object Failure Gate");
        IntermediateEvent objectFailureIE = new IntermediateEvent("Audit Object Failure", objectFailureGate);
        objectFailureGate.addChild(objUnattainable);
        objectFailureGate.addChild(objIncorrect);
        objectFailureGate.addChild(unidentifiedIE);

        // ----- Audit Process Failure branch -----
        // Type I Error (AND)
        Gate typeIGate = new ANDGate("Type I Error Gate");
        IntermediateEvent typeIIEObject = new IntermediateEvent("Type I Error", typeIGate);
        typeIGate.addChild(new BasicEvent("System Compliance/Suitability Error Doesn't Exist", true));
        typeIGate.addChild(new BasicEvent("Error is Detected", false));

        // Type II Error (AND)
        Gate typeIIGate = new ANDGate("Type II Error Gate");
        IntermediateEvent typeIITable = new IntermediateEvent("Type II Error", typeIIGate);
        typeIIGate.addChild(new BasicEvent("System Compliance/Suitability Error Exists", true));
        typeIIGate.addChild(new BasicEvent("Error is Undetected", true));

        Gate processFailureGate = new ANDGate("Audit Process Failure Gate");
        IntermediateEvent processFailureIE = new IntermediateEvent("Audit Process Failure", processFailureGate);
        processFailureGate.addChild(typeIIEObject);
        processFailureGate.addChild(new BasicEvent("Failure of Audit Process Elements", false));
        processFailureGate.addChild(typeIITable);

        // ----- Audit Resource Failure branch -----
        Gate auditorFailureGate = new ORGate("Auditor Failure Gate");
        IntermediateEvent auditorFailureIE = new IntermediateEvent("Auditor Failure", auditorFailureGate);
        auditorFailureGate.addChild(new BasicEvent("Auditor Incompetent", false));
        auditorFailureGate.addChild(new BasicEvent("Auditor Unqualified", false));

        Gate resourceFailureGate = new ORGate("Audit Resource Failure Gate");
        IntermediateEvent resourceFailureIE = new IntermediateEvent("Audit Resource Failure", resourceFailureGate);
        resourceFailureGate.addChild(auditorFailureIE);
        resourceFailureGate.addChild(new BasicEvent("Failure of Other Resources", false));

        // ----- Root -----
        Gate rootGate = new ORGate("Root OR Gate");
        Root root = new Root("Audit Failure", rootGate);
        rootGate.addChild(objectFailureIE);
        rootGate.addChild(processFailureIE);
        rootGate.addChild(resourceFailureIE);

        // ----- Inicia GUI -----
        SwingUtilities.invokeLater(() -> {
            FaultTreeGUI gui = new FaultTreeGUI(root);
            gui.setVisible(true);
        });
    }
}