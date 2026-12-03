/**
 * <p> Module: FoundationsF26 </p>
 * 
 * <p> Description: provides project module insight into binding libraries. </p>
 */
module FoundationsF26 {
    requires javafx.controls;
    requires javafx.fxml;
	requires javafx.graphics;
    requires java.sql;
	requires java.net.http;
    requires org.junit.jupiter.api;

	opens applicationMain to javafx.graphics, javafx.fxml;

	// Let JUnit reach the test classes (several are package-private)
	opens database to org.junit.platform.commons;
	opens gui.addRemoveRoles to org.junit.platform.commons;
	opens gui.aiTools to org.junit.platform.commons;
	opens gui.contributorLessons to org.junit.platform.commons;
	opens gui.curator.searchTerms to org.junit.platform.commons;
	opens gui.lessonLock to org.junit.platform.commons;
	opens jUnitTesting to org.junit.platform.commons;
}
