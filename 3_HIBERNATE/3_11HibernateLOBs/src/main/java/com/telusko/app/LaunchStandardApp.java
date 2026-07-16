package com.telusko.app;

import com.telusko.model.StudentInfo1;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.io.*;

public class  LaunchStandardApp {

    public static void main(String[] args) {

        Configuration config = null;
        SessionFactory sessionFactory = null;
        Session session = null;
        Transaction transaction = null;
        Boolean flag = false;
        FileInputStream fis = null; /// use to read the file from the ram or our system
        byte image[] = null;/// used to store the binary data of image

        FileReader reader = null; /// use to read the textFile from ram or our system
        char textFile[] = null;

        config = new Configuration();

        config.configure();

        config.addAnnotatedClass(StudentInfo1.class);

        sessionFactory = config.buildSessionFactory();

        session = sessionFactory.openSession();

        try {
            fis = new FileInputStream("/home/jatin/Documents/signatur pic.jpg");
            image = new byte[fis.available()]; /// now this image array will be the same as size of the bianry data of the image which we read
            /// now to read that we can do that
            fis.read(image);/// now entire image binary data is stored into this image arr

            /// similarly we can also read the text file

            File file = new File("/home/jatin/Documents/Hibernate_practice.txt");
            reader = new FileReader(file);
            textFile = new char[(int) file.length()]; /// from Long, we have downcast it to int
            reader.read(textFile);

        }
        catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        catch (Exception e){
            e.printStackTrace();
        }


        ///Create Object which is going to be inserted
        StudentInfo1 student = new StudentInfo1();
//        student.setSid(2); /// now there is no need to add this
        student.setSname("Rohan");
        student.setScity("London");
        student.setImage(image);
        student.setTextFile(textFile);

        try {
            /// Step 5 -> For non-SELECT methods we have to begin the Transaction within session ///
            transaction = session.beginTransaction();

            /// Step 6 -> now i, want to insert the entire object ///
            session.persist(student);
            flag = true;

        }
        catch (HibernateException e){
            e.printStackTrace();
        }
        catch (Exception e){
            e.printStackTrace();
        }

        finally {

            if(flag == true){
                /// Step 7 -> Performing Transaction Operations ///
                transaction.commit();
            }
            else{
                transaction.rollback();
            }

            /// Step 8 -> Close the Session ///

            try {
                fis.close();
                reader.close();
            }
            catch (IOException e) {
                e.printStackTrace();
            }
            session.close();
            sessionFactory.close();
        }

    }
}


/// /// ========================= LOBs (Large Objects) ========================= ///
///
/// /*
///
/// LOB stands for Large Object.
///
/// LOBs are used to store large amounts of data in a database.
///
/// Examples:
/// - Images
/// - Audio
/// - Videos
/// - PDF files
/// - Long text
/// - Documents
///
/// Types of LOBs:
///
/// 1. BLOB (Binary Large Object)
///
///    Used to store binary data.
///
///    Examples:
///    - Images
///    - Videos
///    - Audio
///    - PDF files
///
///    Java Type:
///    byte[]
///
///
/// 2. CLOB (Character Large Object)
///
///    Used to store large text data.
///
///    Examples:
///    - Articles
///    - Books
///    - Long descriptions
///    - Notes
///
///    Java Type:
///    String
///
///
/// @Lob Annotation
///
/// The @Lob annotation tells Hibernate that the field contains
/// a large amount of data and should be stored as a Large Object
/// (BLOB or CLOB) in the database.
///
/// Example:
///
/// @Lob
/// private byte[] image;      // Stored as BLOB
///
/// @Lob
/// private String description; // Stored as CLOB
///
/// */




/// /// ========================= Java File Streams ========================= ///
///
/// /*
///
/// Java File Handling mainly consists of two types of Streams.
///
/// 1. Byte Streams
/// 2. Character Streams
///
///
/// 1. Byte Streams
///
/// Used to read/write binary data.
///
/// Examples:
/// - Images
/// - Videos
/// - PDFs
/// - Audio
/// - ZIP files
///
/// Classes:
///
/// FileInputStream
/// - Reads binary data byte by byte.
///
/// FileOutputStream
/// - Writes binary data byte by byte.
///
///
/// 2. Character Streams
///
/// Used to read/write text data.
///
/// Examples:
/// - .txt
/// - .java
/// - .xml
/// - .html
///
/// Classes:
///
/// FileReader
/// - Reads text character by character.
///
/// FileWriter
/// - Writes text character by character.
///
///
/// Buffered Streams
///
/// BufferedReader
/// - Reads text efficiently using an internal buffer.
///
/// BufferedWriter
/// - Writes text efficiently using an internal buffer.
///
/// BufferedInputStream
/// - Reads binary data efficiently.
///
/// BufferedOutputStream
/// - Writes binary data efficiently.
///
///
/// Rule:
///
/// Text Files
/// → FileReader / FileWriter
///
/// Binary Files
/// → FileInputStream / FileOutputStream
///
/// */



/// /// ========================= FileInputStream ========================= ///
///
/// /*
///
/// Definition
/// ----------
///
/// FileInputStream is a Byte Stream class used to read binary data
/// from a file.
///
/// It reads data byte by byte.
///
/// It is mainly used for reading:
///
/// 1. Images
/// 2. Videos
/// 3. Audio Files
/// 4. PDF Files
/// 5. ZIP Files
/// 6. Any Binary File
///
///
/// Syntax
/// ------
///
/// FileInputStream fis =
/// new FileInputStream("File Path");
///
///
/// Example
///
/// FileInputStream fis =
/// new FileInputStream("/home/jatin/Documents/signature pic.jpg");
///
///
/// What happens internally?
/// ------------------------
///
/// Step 1
///
/// The JVM creates a FileInputStream object.
///
///
/// Memory
///
///
/// Heap Memory
///
/// ----------------------------
///
/// FileInputStream Object
///
/// ----------------------------
///
///
/// Step 2
///
/// The constructor receives the file path.
///
/// Example
///
/// "/home/jatin/Documents/signature pic.jpg"
///
///
/// Step 3
///
/// Java asks the Operating System (OS)
/// to open this file.
///
/// If the file exists,
///
/// the OS opens the file and gives Java a
///
/// File Descriptor.
///
/// A File Descriptor is simply an identifier
/// used by the Operating System to access
/// the opened file.
///
///
/// Flow
///
///
/// Java Program
///
///         │
///
///         ▼
///
/// FileInputStream Object
///
///         │
///
///         ▼
///
/// Operating System
///
///         │
///
///         ▼
///
/// Actual File on Hard Disk
///
///
/// Step 4
///
/// FileInputStream stores important information
/// internally.
///
/// Example
///
///
/// FileInputStream
///
/// ----------------------------
///
/// File Path
///
/// Current Position = 0
///
/// File Descriptor
///
/// ----------------------------
///
///
/// Current Position means
///
/// from where Java will start reading.
///
///
/// Initially,
///
/// Current Position = 0
///
/// means
///
/// reading starts from the beginning
/// of the file.
///
///
/// At this stage,
///
/// NO data has been read.
///
/// Only the file has been opened.
///
///
///
/// ==================================================================================
///
/// Creating Byte Array
/// -------------------
///
/// Suppose we write
///
/// byte[] arr = new byte[1024];
///
///
/// Java creates an array of size
///
/// 1024 bytes.
///
///
/// Memory
///
///
/// --------------------------------
///
/// byte[]
///
/// --------------------------------
///
/// 0
///
/// 0
///
/// 0
///
/// 0
///
/// 0
///
/// ...
///
/// 0
///
/// --------------------------------
///
///
/// Initially,
///
/// every byte contains
///
/// 0.
///
/// The array is completely empty.
///
/// No file data has been copied yet.
///
///
///
/// ==================================================================================
///
/// read() Method
/// -------------
///
/// Suppose we write
///
/// int bytesRead = fis.read(arr);
///
///
/// Question:
///
/// What does read() do?
///
/// Answer:
///
/// It copies data from the file into
/// the byte array.
///
///
/// Suppose the image starts like
///
/// 120
///
/// 15
///
/// 80
///
/// 97
///
/// 200
///
/// 43
///
/// ...
///
///
/// After executing
///
/// fis.read(arr);
///
/// Memory becomes
///
///
/// byte[]
///
/// --------------------------------
///
/// 120
///
/// 15
///
/// 80
///
/// 97
///
/// 200
///
/// 43
///
/// ...
///
/// --------------------------------
///
///
/// Notice,
///
/// the array now contains
/// actual bytes of the image.
///
///
/// Therefore,
///
/// read()
///
/// copies bytes from the file
///
/// to the byte array.
///
///
/// ==================================================================================
///
/// Role of Current Position
/// ------------------------
///
/// Initially
///
/// Current Position = 0
///
///
/// Suppose
///
/// 1024 bytes are read.
///
///
/// Current Position becomes
///
///
/// 1024
///
///
/// Now,
///
/// if we again execute
///
/// fis.read(arr);
///
///
/// Java DOES NOT start
/// from the beginning.
///
/// Instead,
///
/// it starts reading from
///
/// Byte Number 1025.
///
///
/// Therefore,
///
/// FileInputStream always remembers
/// where it stopped reading.
///
///
/// Example
///
///
/// Suppose file contains
///
///
/// ABCDEFGHIJK
///
///
/// Array Size = 4
///
///
/// First read()
///
///
/// Array
///
/// A
///
/// B
///
/// C
///
/// D
///
///
/// Current Position = 4
///
///
///
/// Second read()
///
///
/// Array
///
/// E
///
/// F
///
/// G
///
/// H
///
///
/// Current Position = 8
///
///
///
/// Third read()
///
///
/// Array
///
/// I
///
/// J
///
/// K
///
///
/// Only 3 bytes were available.
///
///
///
/// Fourth read()
///
///
/// Nothing remains.
///
/// Therefore,
///
/// read()
///
/// returns
///
/// -1
///
///
/// -1 means
///
/// End Of File (EOF).
///
///
/// ==================================================================================
///
/// Return Value of read()
/// ----------------------
///
/// Suppose
///
/// 1024 bytes are read.
///
///
/// read() returns
///
/// 1024
///
///
/// Suppose
///
/// only
///
/// 350 bytes remain.
///
///
/// read() returns
///
/// 350
///
///
/// Suppose
///
/// no bytes remain.
///
///
/// read() returns
///
/// -1
///
///
/// Therefore,
///
/// the return value tells
///
/// how many bytes were actually read.
///
///
/// ==================================================================================
///
/// Why use while Loop?
/// -------------------
///
/// Suppose
///
/// the file size is
///
/// 10 MB.
///
///
/// Can
///
/// byte[] arr = new byte[1024];
///
/// store
///
/// 10 MB?
///
/// NO.
///
///
/// It stores only
///
/// 1024 bytes.
///
///
/// Therefore,
///
/// we repeatedly read
///
/// 1024 bytes
///
/// until
///
/// End Of File.
///
///
/// Example
///
///
/// byte[] arr = new byte[1024];
///
/// int bytesRead;
///
/// while((bytesRead = fis.read(arr)) != -1){
///
///       // Process Data
///
/// }
///
///
/// Working
///
///
/// Read First 1024 Bytes
///
/// ↓
///
/// Process Data
///
/// ↓
///
/// Read Next 1024 Bytes
///
/// ↓
///
/// Process Data
///
/// ↓
///
/// Read Next 1024 Bytes
///
/// ↓
///
/// ...
///
/// ↓
///
/// read() returns -1
///
/// ↓
///
/// Stop Reading
///
///
/// ==================================================================================
///
/// Why use byte[] instead of reading one byte?
/// -------------------------------------------
///
/// Suppose we read
///
/// one byte at a time.
///
///
/// File
///
/// ↓
///
/// 1 Byte
///
/// ↓
///
/// 1 Byte
///
/// ↓
///
/// 1 Byte
///
/// ↓
///
/// 1 Byte
///
///
/// This is very slow.
///
///
/// Instead,
///
/// Java reads
///
/// 1024 bytes
///
/// (or any buffer size)
///
/// at once.
///
///
/// This reduces
///
/// the number of file accesses,
///
/// making reading much faster.
///
///
/// Therefore,
///
/// byte[] acts as a Buffer.
///
///
/// ==================================================================================
///
/// Closing the Stream
/// ------------------
///
/// After completing reading,
///
/// we write
///
///
/// fis.close();
///
///
/// This closes the file.
///
///
/// Why?
///
/// Because
///
/// the Operating System releases
///
/// the File Descriptor
///
/// and other resources.
///
///
/// If we don't close the stream,
///
/// system resources remain occupied.
///
///
/// ==================================================================================
///
/// Complete Flow
/// -------------
///
/// Actual File
///
///         │
///
///         ▼
///
/// Operating System
///
///         │
///
///         ▼
///
/// FileInputStream Object
///
///         │
///
///         ▼
///
/// Current Position = 0
///
///         │
///
///         ▼
///
/// byte[] Buffer Created
///
///         │
///
///         ▼
///
/// read()
///
///         │
///
///         ▼
///
/// Copies Bytes Into Array
///
///         │
///
///         ▼
///
/// Current Position Updated
///
///         │
///
///         ▼
///
/// read() Again
///
///         │
///
///         ▼
///
/// Copies Next Bytes
///
///         │
///
///         ▼
///
/// ...
///
///         │
///
///         ▼
///
/// read() Returns -1
///
///         │
///
///         ▼
///
/// End Of File
///
///         │
///
///         ▼
///
/// close()
///
///
/// ==================================================================================
///
/// Important Points
/// ----------------
///
/// 1. FileInputStream is a Byte Stream.
///
/// 2. It is used for reading binary files.
///
/// 3. It reads data byte by byte.
///
/// 4. The constructor opens the file.
///
/// 5. The Operating System provides a File Descriptor.
///
/// 6. Current Position keeps track of where reading stopped.
///
/// 7. read() copies bytes from the file into the byte array.
///
/// 8. byte[] acts as a temporary Buffer.
///
/// 9. read() returns the number of bytes actually read.
///
/// 10. read() returns -1 when the End Of File (EOF) is reached.
///
/// 11. The same byte array is reused repeatedly while reading the file.
///
/// 12. Always close the stream after completing the operation.
///
/// */