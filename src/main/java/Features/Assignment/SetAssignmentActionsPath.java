package Features.Assignment;

//import Features.StorageManagementSystem.Operations.Add.AddCheckFolderOrFileS2;

//import Features.StorageManagementSystem.Operations.Add.AddFolder;
//import Features.StorageManagementSystem.Operations.Selector;

import DataManage.ActionsDTO;

public class SetAssignmentActionsPath {
    static void set(){
        AssignmentActions.setAssignmentGroupAction("Advertise", Advertise.getINSTANCE());

        AssignmentActions.setAction("/add_an_assignment", AddAssignment.getINSTANCE());
        AssignmentActions.setAction("Title", Title.getINSTANCE());
        AssignmentActions.setAction("File", File.getINSTANCE());
        AssignmentActions.setAction("Deadline", DeadLine.getINSTANCE());
        AssignmentActions.setAction("Advertise", Advertise.getINSTANCE());
        ActionsDTO.setNewAction("StudentsFiles", StudentsFiles.getINSTANCE());
        AssignmentActions.setAction("SaveFiles", SaveFiles.getINSTANCE());
        AssignmentActions.setAction("/get_your_assignment_titles", GetTitles.getINSTANCE());
        AssignmentActions.setAction("/get_your_assignment_files", GetFiles.getINSTANCE());
        AssignmentActions.setAction("GetFilesS1", GetFilesS1.getINSTANCE());
        AssignmentActions.setAction("/get_students_assignment_files", GetStudentFiles.getINSTANCE());
        AssignmentActions.setAction("GetStudentFilesS1", GetStudentFilesS1.getINSTANCE());
        AssignmentActions.setAction("Cancel", Cancel.getINSTANCE());
    }
}
