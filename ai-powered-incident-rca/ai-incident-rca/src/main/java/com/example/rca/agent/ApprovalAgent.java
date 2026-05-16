package com.example.rca.agent;

import com.example.rca.model.IncidentState;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class ApprovalAgent {

    public void execute(
            IncidentState state
    ) {

        System.out.println("\n========== HUMAN APPROVAL ==========");

        System.out.println("\nGenerated RCA:\n");
        System.out.println(state.getAnalysis());

        System.out.println("\nApprove RCA? (yes/no)");

        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();

        boolean approved =
                input.equalsIgnoreCase("yes");

        state.setHumanApproved(approved);

        System.out.println(
                "\nHuman Approval Status: " + approved
        );
    }
}