import java.io.*;
import org.apache.logging.log4j.*;
import jp.co.extreme.base.log.*;
import jp.co.extreme.base.log.log4j.*;
import jp.co.extreme.base.runtime.*;
import jp.co.extreme.module.tbcp.common.*;


/**
 * CSV Comparison
 */
public class CsvComparison {

  public static void main(String[] args) throws Exception {
    // Creating Log4j
    Logger l4jLogger = LogManager.getLogger();
    // Wrapping log4j
    BsLogger logger = new BsLoggerLog4j(l4jLogger);

    // Setup target files.
    File file1 = new File(BsRuntimeUtil.getUserDir(), "test_data/test1.csv");
    File file2 = new File(BsRuntimeUtil.getUserDir(), "test_data/test2.csv");

    // Setup conditions.
    TbcpCondition condition = new TbcpCondition();
    condition.workbook1 = true;
    condition.csv = true;
    condition.exportDir = new File(System.getProperty("user.home"));

    // Comparison execution.
    TbcpCsvComparator csvComparator = new TbcpCsvComparator();
    csvComparator.setLogger(logger);
    csvComparator.condition = condition;
    csvComparator.compare(file1, file2);

    logger.info("It is completed.");
  }

}