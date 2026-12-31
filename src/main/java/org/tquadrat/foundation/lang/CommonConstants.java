/*
 * ============================================================================
 * Copyright © 2002-2026 by Thomas Thrien.
 * All Rights Reserved.
 * ============================================================================
 * Licensed to the public under the agreements of the GNU Lesser General Public
 * License, version 3.0 (the "License"). You may obtain a copy of the License at
 *
 *      http://www.gnu.org/licenses/lgpl.html
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations
 * under the License.
 */

package org.tquadrat.foundation.lang;

import static java.lang.System.lineSeparator;
import static java.math.RoundingMode.HALF_EVEN;
import static org.apiguardian.api.API.Status.DEPRECATED;
import static org.apiguardian.api.API.Status.STABLE;

import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.PropertyResourceBundle;
import java.util.TimeZone;
import java.util.function.Predicate;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.annotation.UtilityClass;
import org.tquadrat.foundation.exception.PrivateConstructorForStaticClassCalledError;

/**
 *  <p>{@summary This class provides a bunch of commonly used constants.}</p>
 *  <p>The constants are arranged into several categories.</p>
 *  <ul>
 *      <li>Physical constants like gravity and speed of light.</li>
 *      <li>XML constants, like often used names for entities and
 *      attributes.</li>
 *      <li>Miscellaneous constants like the empty string or the null
 *      char.</li>
 *  </ul>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: CommonConstants.java 1368 2026-12-31 16:40:29Z tquadrat $
 *  @since 0.0.5
 *
 *  @UMLGraph.link
 */
@SuppressWarnings( {"UnnecessaryUnicodeEscape"} )
@ClassVersion( sourceVersion = "$Id: CommonConstants.java 1368 2026-12-31 16:40:29Z tquadrat $" )
@UtilityClass
public final class CommonConstants
{
        /*-----------*\
    ====** Constants **========================================================
        \*-----------*/
    //---* Some character constants *------------------------------------------
    /**
     *  <p>{@summary The horizontal ellipsis: &hellip;
     *  (&amp;hellip;/&amp;#8230;/&amp;#x2026;/\u2026).}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final char CHAR_ELLIPSIS = '\u2026';

    /**
     *  <p>{@summary The hyphen character
     *  (&amp;#8208;/&amp;#x2010;/\u2010/HYPHEN).}</p>
     *  <p>This is different from the character '&#x002D;' (HYPHEN-MINUS),
     *  although it looks similar. This character can be used as a replacement
     *  for the HYPHEN-MINUS in contexts where HYPHEN-MINUS has a special
     *  meaning.</p>
     */
    /*
     * For some reason, Javadoc refuses to accept both &#8208; and &#x2010;
     * as valid entities.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final char CHAR_HYPHEN = '\u2010';

    /**
     *  <p>{@summary The non-breaking space character
     *  (&amp;#x00A0;/\u00A0).}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final char CHAR_NBSP = '\u00A0';

    /**
     *  <p>{@summary The  small non-breaking space character
     *  (&amp;#x202F;/\u202F).}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final char CHAR_NNBSP = '\u202F';

    /**
     *  <p>{@summary The zero-width non-breaking space character; in fact, the
     *  'word joiner' character that should be used instead of the original
     *  character.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final char CHAR_ZWNBSP = '\u2060';

    //---* Empty Array Constants *---------------------------------------------
    /**
     *  An empty array of
     *  {@link Object}
     *  objects.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final Object [] EMPTY_Object_ARRAY = new Object [0];

    /**
     *  <p>{@summary An empty array of
     *  {@link String}
     *  instances.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String [] EMPTY_String_ARRAY = new String [0];

    //---* Numerical constants that are not in Math *--------------------------
    /**
     *  <p>{@summary The Gravity constant:
     *  6.672E-11&nbsp;(N&nbsp;*&nbsp;m<sup>2</sup>)/(kg<sup>2</sup>).} An
     *  alternative unit for the constant is
     *  (m<sup>3</sup>)/(kg&nbsp;*&nbsp;s<sup>2</sup>).</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final BigDecimal GRAVITY_CONSTANT = new BigDecimal( "6.672E-11" );

    /**
     *  <p>{@summary &pi; as an instance of
     *  {@link BigDecimal}.}
     *  The value is taken from
     *  {@link StrictMath#PI}.</p>
     */
    @SuppressWarnings( "FieldNamingConvention" )
    @API( status = STABLE, since = "0.25.17" )
//    public static final BigDecimal PI = BigDecimal.valueOf( StrictMath.PI );
    public static final BigDecimal PI = new BigDecimal(
    """
        3.14159265358979323846264338327950288419716939937510582097494459230781\
        6406286208998628034825342117067982148086513282306647093844609550582231\
        7253594081284811174502841027019385211055596446229489549303819644288109\
        7566593344612847564823378678316527120190914564856692346034861045432664\
        8213393607260249141273724587006606315588174881520920962829254091715364\
        3678925903600113305305488204665213841469519415116094330572703657595919\
        5309218611738193261179310511854807446237996274956735188575272489122793\
        818301194912\
        """ ).setScale( 500, HALF_EVEN );

    /**
     *  <p>{@summary The speed of light in km per second =
     *  299792.458&nbsp;km/s.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final BigDecimal SPEED_OF_LIGHT =  new BigDecimal( "299792.458" );

    /**
     *  <p>{@summary The value for 1 G: 9.80665&nbsp;m/(s<sup>2</sup>)}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final BigDecimal STANDARD_G =  new BigDecimal( "9.80665" );

    /**
     *  <p>{@summary The time between 1582-10-15T00:00 (the start of the
     *  Gregorian calendar) and 1970-01-01T00:00 (the beginning of the "Epoch")
     *  in seconds: {@value}.}</p>
     *  <p>This constant is used for example to determine the number of
     *  nanoseconds since the beginning of the Gregorian calendar, and that is
     *  used to create UUIDs based on time and location.</p>
     *
     *  @see java.util.UUID
     */
    @SuppressWarnings( "FieldNamingConvention" )
    @API( status = STABLE, since = "0.0.5" )
    public static final long TIME_DELTA_BEGINGREGORIAN2BEGINEPOCH = 12219292800L;

    /**
     *  <p>{@summary The length of a (tropical) year in days, according to SI:
     *  365.242190517&nbsp;d.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final BigDecimal TROPICAL_YEAR =  new BigDecimal( "365.242190517" );

    //---* Names of System Environment variables *-----------------------------
    /*
     * Most of these depend on the underlying operating environment, but some
     * are commonly used on all operating systems.
     */
    /**
     *  <p>{@summary The Java installation directory: {@value}.}</p>
     *
     *  @see #PROPERTY_JAVA_HOME
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String ENV_JAVA_HOME = "JAVA_HOME";

    //---* Names of System Properties *----------------------------------------
    /**
     *  <p>{@summary The system property for the application id as used by the
     *  logging sub-system: {@value}.}</p>
     *  <p>For details on this refer to the project {@code logging}.</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_APPLICATIONID = "org.tquadrat.logging.applicationId";

    /**
     *  <p>{@summary The vested system property for the current class path:
     *  {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_CLASSPATH = "java.class.path";

    /**
     *  <p>{@summary The vested system property for the architecture of the
     *  current CPU: {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_CPUARCHITECTURE = "os.arch";

    /**
     *  <p>{@summary The vested system property for the default file encoding
     *  used by the JVM: {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.6" )
    public static final String PROPERTY_FILE_ENCODING = "file.encoding";

    /**
     *  <p>{@summary The system property providing the flag that indicates
     *  whether the program is running in a headless mode, meaning that is
     *  does not have any kind of a graphical user interface: {@value}.}</p>
     *  <p>Instead of checking the property directly, a call to
     *  {@code java.awt.GraphicsEnvironment#isHeadless()} will return the same
     *  result, but it would require to add the module {@code java.desktop} to
     *  the dependencies of the current module.</p>
     *  <p>JavaFX does not have a headless mode as such (although there are
     *  several solutions for headless testing of JavaFX applications), but
     *  this flag can still be used to decide whether a JavaFX can run or not:
     *  basically, AWT, Swing and JavaFX need the same resources, a keyboard, a
     *  mouse and a graphical display.</p>
     *
     *  @see <a href="https://www.oracle.com/technical-resources/articles/javase/headless.html">Using Headless Mode in the Java SE Platform</a>
     */
    @API( status = STABLE, since = "0.1.0" )
    public static final String PROPERTY_HEADLESS = "java.awt.headless";

    /**
     *  <p>{@summary The system property that is used to enable the debug mode:
     *  {@value}.}</p>
     *  {@ignore {@systemProperty isDebug}}
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_IS_DEBUG = "isDebug";

    /**
     *  <p>{@summary The system property that is used to enable the test mode:
     *  {@value}.}</p>
     *  {@ignore {@systemProperty isTest}}
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_IS_TEST = "isTest";

    /**
     *  <p>{@summary The vested system property for the Java installation
     *  directory: {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_JAVA_HOME = "java.home";

    /**
     *  <p>{@summary The system property for the name of the Java runtime:
     *  {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_JAVA_RUNTIME = "java.runtime.name";

    /**
     *  <p>{@summary The vested system property for the Java vendor:
     *  {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_JAVA_VENDOR = "java.vendor";

    /**
     *  <p>{@summary The vested system property for the homepage URL of the
     *  Java vendor: {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_JAVA_VENDOR_URL = "java.vendor.url";

    /**
     *  <p>{@summary The vested system property for the Java version:
     *  {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_JAVA_VERSION = "java.version";

    /**
     *  <p>{@summary The vested system property for the name of the current
     *  JVM: {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_JVM_NAME = "java.vm.name";

    /**
     *  <p>{@summary The vested system property for the name of the vendor for
     *  the current JVM: {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_JVM_VENDOR = "java.vm.vendor";

    /**
     *  <p>{@summary The vested system property for the version of the current
     *  JVM: {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_JVM_VERSION = "java.vm.version";

    /**
     *  <p>{@summary The vested system property for the line separator:
     *  {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_LINE_SEPARATOR = "line.separator";

    /**
     *  <p>{@summary The optional system property for the name of the class
     *  that provides the configuration the JDK logger: {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_LOGGING_CONFIG_CLASS = "java.util.logging.config.class";

    /**
     *  <p>{@summary The optional system property for the name of the
     *  configuration file for the JDK logger: {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_LOGGING_CONFIG_FILE = "java.util.logging.config.file";

    /**
     *  <p>{@summary The optional system property for enabling java mail
     *  session debug: {@value}.}</p>
     *  <p>This flag will not be recognised automatically. Refer to the
     *  documentation of {@code javax.mail.Session}.
     */
    @API( status = STABLE, since = "0.1.0" )
    public static final String PROPERTY_MAIL_SESSION_DEBUG = "javax.mail.Session.debug";

    /**
     *  <p>{@summary The (vested [?]) system property for the current module
     *  path: {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_MODULEPATH = "jdk.module.path";

    /**
     *  <p>{@summary The system property for the name of the packages with URL
     *  protocol handlers: {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_NET_PROTOCOL_PKGS = "java.protocol.handler.pkgs";

    /**
     *  <p>{@summary The vested system property for the name of the current
     *  operating system: {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_OSNAME = "os.name";

    /**
     *  <p>{@summary The vested system property for the version of the current
     *  operating system: {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_OSVERSION = "os.version";

    /**
     *  <p>{@summary The system property for the location of the system
     *  preferences files on a UNIX/Linux system: {@value}.}</p>
     *  <p>If not set, the location is {@code /etc/}, resulting to
     *  {@code /etc/.java/.systemPrefs}.</p>
     *  <p>If the default location is used, the respective folder has to be
     *  created by a user with {@code root} permissions; the files in there
     *  should have the rights 544, while the folder and its sub-folders should
     *  have 755.</p>
     */
    @API( status = STABLE, since = "0.0.6" )
    public static final String PROPERTY_PREFS_ROOT_SYSTEM = "java.util.prefs.systemRoot";

    /**
     *  <p>{@summary The system property for the location of the user
     *  preferences files on a UNIX/Linux system: {@value}.}</p>
     *  <p>If not set, the location is {@code ~/}, resulting to
     *  {@code ~/.java/.userPrefs/}.</p>
     */
    @API( status = STABLE, since = "0.0.6" )
    public static final String PROPERTY_PREFS_ROOT_USER = "java.util.prefs.userRoot";

    /**
     *  <p>{@summary The system property for the synchronisation interval of
     *  the preferences on a UNIX/Linux system, in seconds: {@value}.}</p>
     *  <p>If not set, the interval is 30 seconds. The minimum value is one
     *  second.</p>
     */
    @API( status = STABLE, since = "0.0.6" )
    public static final String PROPERTY_PREFS_SYNC = "java.util.prefs.syncInterval";

    /**
     *  <p>{@summary The system property that is used to force the encoding for
     *  a
     *  {@link PropertyResourceBundle}:
     *  {@value}.} Valid values are &quot;{@code UTF-8}&quot; and
     *  &quot;{@code ISO-8859-1}&quot;.</p>
     */
    @API( status = STABLE, since = "0.1.0" )
    public static final String PROPERTY_RESOURCEBUNDLE_ENCODING = "java.util.PropertyResourceBundle.encoding";

    /**
     *  <p>{@summary The system property for the class name of the SAX XML
     *  parser factory:
     *  {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.7" )
    public static final String PROPERTY_SAX_PARSER_FACTORY = "javax.xml.parsers.SAXParserFactory";

    /**
     *  The system property for the name of the file with the SSL key store:
     *  {@value}.
     */
    @API( status = STABLE, since = "0.0.7" )
    public static final String PROPERTY_SSL_KEYSTORE = "javax.net.ssl.keyStore";

    /**
     *  <p>{@summary The system property for the password for the SSL key
     *  store: {@value}.}</p>
     *
     *  @see #PROPERTY_SSL_KEYSTORE
     */
    @API( status = STABLE, since = "0.0.7" )
    public static final String PROPERTY_SSL_KEYSTORE_PASSWORD = "javax.net.ssl.keyStorePassword";

    /**
     *  <p>{@summary The vested system property for the name of the
     *  {@code temp} folder that is used by the current user: {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_TEMPFOLDER = "java.io.tmpdir";

    /**
     *  The system property for the country code setting for the current user:
     *  {@value}.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_USER_COUNTRY = "user.country";

    /**
     *  The vested system property for the name of the current working
     *  directory of the current user: {@value}.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_USER_DIR = "user.dir";

    /**
     *  The vested system property for the name of the home directory of the
     *  current user: {@value}.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_USER_HOME = "user.home";

    /**
     *  The system property for the language code setting the current user:
     *  {@value}.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_USER_LANG = "user.language";

    /**
     *  The vested system property for the name of the current user: {@value}.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String PROPERTY_USER_NAME = "user.name";

    /**
     *  The system property for the time zone setting the current user:
     *  {@value}.
     */
    @API( status = STABLE, since = "0.0.6" )
    public static final String PROPERTY_USER_TIMEZONE = "user.timezone";

    //---* Character sets *----------------------------------------------------
    /**
     *  The reference to the ASCII character set.
     *
     *  @see StandardCharsets
     */
    @SuppressWarnings( "FieldNamingConvention" )
    @API( status = STABLE, since = "0.0.5" )
    public static final Charset ASCII = StandardCharsets.US_ASCII;

    /**
     *  The reference to the ISO-8859-1 character set.
     *
     *  @see StandardCharsets
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final Charset ISO8859_1 = StandardCharsets.ISO_8859_1;

    /**
     *  The reference to the US-ASCII character set; this is the same as the
     *  {@linkplain #ASCII}
     *  character set.
     *
     *  @see StandardCharsets
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final Charset US_ASCII = StandardCharsets.US_ASCII;

    /**
     *  The reference to the UTF-8 character set.
     *
     *  @see StandardCharsets
     */
    @SuppressWarnings( "FieldNamingConvention" )
    @API( status = STABLE, since = "0.0.5" )
    public static final Charset UTF8 = StandardCharsets.UTF_8;

    //---* Timezones *---------------------------------------------------------
    /**
     *  The basic time zone (the time zone for the 'Universal Time Code').
     *
     *  @deprecated As the {@code java.util.Date} API is now obsolete, also the
     *      related classes, like {@code java.util.TimeZone} should be used no
     *      longer.
     */
    @Deprecated( since = "0.4.4", forRemoval = true )
    @SuppressWarnings( "UseOfObsoleteDateTimeApi" )
    @API( status = DEPRECATED, since = "0.0.5" )
    public static final TimeZone UTC;

    /**
     *  <p>{@summary The basic time zone (the time zone for the 'Universal Time
     *  Code').}</p>
     *
     *  @deprecated Use
     *      {@link ZoneOffset#UTC}
     *      instead.
     */
    @Deprecated( since = "0.4.4", forRemoval = false )
    @API( status = DEPRECATED, since = "0.0.6" )
    public static final ZoneId ZONE_UTC = ZoneOffset.UTC;

    //---* Constants that are useful in conjunction with XML *-----------------
    /**
     *  The lead-in for a CDATA wrapped String: {@value}
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String CDATA_LEADIN = "<![CDATA[";

    /**
     *  The lead-out for a CDATA wrapped String: {@value}
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String CDATA_LEADOUT = "]]>";

    //---* The names of some system thread groups *----------------------------
    /**
     *  The name of the main thread group: {@value}.<br>
     *  <br>This is the group of the main thread.
     */
    @API( status = STABLE, since = "0.0.6" )
    public static final String THREADGROUP_MAIN = "main";

    /**
     *  The name of the system thread group: {@value}.<br>
     *  <br>This is the group of several system threads and the parent thread
     *  group for the main thread group.
     */
    @API( status = STABLE, since = "0.0.6" )
    public static final String THREADGROUP_SYSTEM = "system";

    //---* Often used XML Element and Attribute names *------------------------
    /**
     *  The attribute name for an XML attribute holding a category of something:
     *  {@value}.
     *
     *  @see #XMLATTRIBUTE_Type
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLATTRIBUTE_Category = "category";

    /**
     *  The attribute name for an XML attribute holding a class name: {@value}.
     *
     *  @see #XMLATTRIBUTE_Type
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLATTRIBUTE_Class = "class";

    /**
     *  The attribute name for an XML attribute holding a date, usually without
     *  the time information: {@value}.
     *
     *  @see #XMLATTRIBUTE_Time
     *  @see #XMLATTRIBUTE_Timestamp
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLATTRIBUTE_Date = "date";

    /**
     *  The attribute name for an XML attribute holding a file name: {@value}.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLATTRIBUTE_File = "file";

    /**
     *  The attribute name for the XML id attribute: {@value}.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLATTRIBUTE_Id = "xml:id";

    /**
     *  The attribute name for the XML idref attribute: {@value}.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLATTRIBUTE_IdRef = "idref";

    /**
     *  <p>{@summary The attribute name for the XML language attribute:
     *  {@value}.}</p>
     *  <p>This reserved attribute takes an ISO639 language identifier as
     *  value. It indicates the language of the body of the element.</p>
     */
    @API( status = STABLE, since = "0.1.0" )
    public static final String XMLATTRIBUTE_Language = "xml:lang";

    /**
     *  The attribute name for the XML name attribute: {@value}.<br>
     *  <br>Only names that follow exact rules for their character set can be
     *  stored in XML attributes, but free names have to be stored as XML
     *  elements.
     *
     *  @see #XMLELEMENT_Name
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLATTRIBUTE_Name = "name";

    /**
     *  The name for the node id XML attribute: {@value}.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLATTRIBUTE_NodeId = "node";

    /**
     *  The name for the PID XML attribute: {@value}.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLATTRIBUTE_PID = "pid";

    /**
     *  The name for the reference XML attribute: {@value}.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLATTRIBUTE_Reference = "reference";

    /**
     *  The name for the sequence number XML attribute: {@value}.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLATTRIBUTE_SequenceNumber = "sequenceNumber";

    /**
     *  The name for the status XML attribute: {@value}.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLATTRIBUTE_Status = "status";

    /**
     *  The attribute name for an XML attribute holding a time, usually without
     *  the date information: {@value}.
     *
     *  @see #XMLATTRIBUTE_Date
     *  @see #XMLATTRIBUTE_Timestamp
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLATTRIBUTE_Time = "time";

    /**
     *  The name for an XML attribute holding a date/time: {@value}.
     *
     *  @see #XMLATTRIBUTE_Date
     *  @see #XMLATTRIBUTE_Time
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLATTRIBUTE_Timestamp = "timestamp";

    /**
     *  The name for an XML attribute holding a type, in the sense of a
     *  <i>category</i> or <i>model</i>, and <i>usually</i> not in the sense
     *  this term is used in the context of programming languages: {@value}.
     *
     *  @see #XMLATTRIBUTE_Category
     *  @see #XMLATTRIBUTE_Class
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLATTRIBUTE_Type = "type";

    /**
     *  The name for the user id XML attribute: {@value}.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLATTRIBUTE_UserId = "userId";

    /**
     *  The name for the version XML attribute: {@value}.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLATTRIBUTE_Version = "version";

    /**
     *  <p>{@summary The attribute name for the XML space attribute:
     *  {@value}.}</p>
     *  <p>This reserved attribute indicates whether any whitespace inside the
     *  element is significant and should not be altered by the XML processor.
     *  The attribute can take one of two enumerated values:</p>
     *  <dl>
     *      <dt>{@code preserve}</dt>
     *          <dd>The XML application preserves all whitespace (newlines,
     *          spaces, and tabs) present within the element.</dd>
     *      <dt>{@code default}</dt>
     *          <dd>The XML processor uses its default processing rules when
     *          deciding to preserve or discard the whitespace inside the
     *          element.</dd>
     *  </dl>
     */
    @API( status = STABLE, since = "0.1.0" )
    public static final String XMLATTRIBUTE_Whitespace = "xml:space";

    /**
     *  The element name for an XML element representing a comment:
     *  {@value}.<br>
     *  <br>This is not an XML comment (they will be written as
     *  <code>&lt;!--&nbsp;&hellip;&nbsp;--&gt;</code> in the XML stream) but
     *  data that is semantically a <i>comment</i> (like a {@code description},
     *  see
     *  {@linkplain #XMLELEMENT_Description below}).
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLELEMENT_Comment = "comment";

    /**
     *  The element name for an XML element holding a date, usually without
     *  the time information: {@value}.
     *
     *  @see #XMLELEMENT_Time
     *  @see #XMLELEMENT_Timestamp
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLELEMENT_Date = "date";

    /**
     *  The element name for an XML element representing a description of some
     *  kind: {@value}.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLELEMENT_Description = "description";

    /**
     *  The element name for an XML element containing a message: {@value}.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLELEMENT_Message = "message";

    /**
     *  The element name for an XML element representing a name of some
     *  kind: {@value}.<br>
     *  <br>Only names that follow exact rules for their character set can be
     *  stored in XML attributes, but free names have to be stored as XML
     *  elements.
     *
     *  @see #XMLATTRIBUTE_Name
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLELEMENT_Name = "name";

    /**
     *  The element name for an XML element holding text: {@value}.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLELEMENT_Text = "text";

    /**
     *  The element name for an XML element holding a time, usually without
     *  the date information: {@value}.
     *
     *  @see #XMLELEMENT_Date
     *  @see #XMLELEMENT_Timestamp
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLELEMENT_Time = "time";

    /**
     *  The name for an XML element holding a date/time: {@value}.
     *
     *  @see #XMLELEMENT_Date
     *  @see #XMLELEMENT_Time
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String XMLELEMENT_Timestamp = "timestamp";

    //---* Other useful constants *--------------------------------------------
    /**
     *  <p>{@summary The line terminator as defined by the underlying operating
     *  system.}</p>
     *
     *  @see #PROPERTY_LINE_SEPARATOR
     *  @see System#lineSeparator()
     */
    @SuppressWarnings( "FieldNamingConvention" )
    @API( status = STABLE, since = "0.0.5" )
    public static final String CR;

    /**
     *  <p>{@summary The decimal separator for the current locale.}</p>
     *
     *  @see DecimalFormatSymbols#getDecimalSeparator()
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final char DECIMAL_SEPARATOR;

    /**
     *  <p>{@summary The default application id if nothing else could be used:
     *  {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String DEFAULT_APPLICATION_ID = "Default Program Main";

    /**
     *  <p>{@summary The empty string.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String EMPTY_STRING;

    /**
     *  <p>{@summary An empty char sequence.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final CharSequence EMPTY_CHARSEQUENCE;

    /**
     *  <p>{@summary The End-Of-File marker for IO streams: {@value}.}</p>
     */
    @SuppressWarnings( "FieldNamingConvention" )
    @API( status = STABLE, since = "0.0.5" )
    public static final int EOF = -1;

    /**
     *  <p>{@summary The index value indicating that nothing was found:
     *  {@value}.} See for example
     *  {@link String#indexOf(int)}.</p>
     */
    @API( status = STABLE, since = "0.1.0" )
    public static final int NOT_FOUND = -1;

    /**
     *  <p>{@summary A String containing only {@code NUL} (the
     *  {@link #NULL_CHAR}).}</p>
     */
    @SuppressWarnings( "FieldNamingConvention" )
    @API( status = STABLE, since = "0.1.0" )
    public static final String NUL;

    /**
     *  <p>{@summary The null character.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final char NULL_CHAR;

    /**
     *  <p>{@summary A String containing the sequence &quot;null&quot;.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String NULL_STRING;

    /**
     *  <p>{@summary The grouping separator for the current locale, used with
     *  large numbers to separate thousands.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final char THOUSANDS_SEPARATOR;

    /**
     *  <p>{@summary A String containing the sequence {@value}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final String UNKNOWN_STRING = "<UNKNOWN>";

    //---* Lambdas *-----------------------------------------------------------
    /**
     *  Returns {@true} if the provided reference is {@null}
     *  otherwise returns {@false}.
     *
     *  @see Objects#isNull(Object)
     *  @see Predicate
     */
    @SuppressWarnings( "TypeParameterExplicitlyExtendsObject" )
    @API( status = STABLE, since = "0.0.5" )
    public static final Predicate<? extends Object> IS_NULL = Objects::isNull;

    /**
     *  Returns {@true} if the provided reference is non-{@null}
     *  otherwise returns {@false}.
     *
     *  @see Objects#nonNull(Object)
     *  @see Predicate
     */
    @SuppressWarnings( "TypeParameterExplicitlyExtendsObject" )
    @API( status = STABLE, since = "0.0.5" )
    public static final Predicate<? extends Object> NON_NULL = Objects::nonNull;

    //---* Initialise ... *----------------------------------------------------
    static
    {
        CR = lineSeparator();

        final var format = (DecimalFormat) NumberFormat.getInstance();
        final var symbols = format.getDecimalFormatSymbols();
        DECIMAL_SEPARATOR = symbols.getDecimalSeparator();
        THOUSANDS_SEPARATOR = symbols.getGroupingSeparator();

        EMPTY_STRING = "";
        EMPTY_CHARSEQUENCE = EMPTY_STRING;
        NULL_CHAR = '\u0000';
        NUL = Character.toString( NULL_CHAR );

        /*
         * The cast is required because if omitted, String.valueOf( char [] )
         * would be called. This in turn would cause an unwanted
         * NullPointerException.
         */
        NULL_STRING = String.valueOf( (Object) null ).intern();

        UTC = TimeZone.getTimeZone( ZONE_UTC );
    }

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@noInstance}}</p>
     */
    private CommonConstants() { throw new PrivateConstructorForStaticClassCalledError( CommonConstants.class ); }
}
//  class CommonConstants

/*
 *  End of File
 */