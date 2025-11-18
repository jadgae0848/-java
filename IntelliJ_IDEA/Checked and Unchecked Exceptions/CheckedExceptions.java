package com.xworkz.exception.internal;

import java.rmi.AlreadyBoundException;
import java.awt.AWTException;
import java.util.prefs.BackingStoreException;
import javax.management.BadAttributeValueExpException;
import javax.management.BadBinaryOpValueExpException;
import javax.security.auth.RefreshFailedException;
import javax.swing.text.BadLocationException;
import javax.management.BadStringOperationException;
import java.util.concurrent.BrokenBarrierException;
import java.security.cert.CertificateException;
import java.util.zip.DataFormatException;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.security.auth.DestroyFailedException;
import java.util.concurrent.ExecutionException;
import javax.swing.tree.ExpandVetoException;
import java.awt.FontFormatException;
import java.security.GeneralSecurityException;
import org.ietf.jgss.GSSException;
import java.lang.instrument.IllegalClassFormatException;
import java.beans.IntrospectionException;
import javax.sound.midi.InvalidMidiDataException;
import java.util.prefs.InvalidPreferencesFormatException;
import javax.management.modelmbean.InvalidTargetObjectTypeException;
import java.io.IOException;
import javax.management.JMException;
import javax.xml.crypto.KeySelectorException;
import java.lang.invoke.LambdaConversionException;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.midi.MidiUnavailableException;
import javax.naming.NamingException;
import java.awt.geom.NoninvertibleTransformException;
import java.rmi.NotBoundException;
import java.text.ParseException;
import javax.xml.parsers.ParserConfigurationException;
import java.awt.print.PrinterException;
import javax.print.PrintException;
import java.security.PrivilegedActionException;
import java.beans.PropertyVetoException;
import java.lang.ReflectiveOperationException;
import org.xml.sax.SAXException;
import javax.script.ScriptException;
import java.rmi.server.ServerNotActiveException;
import java.sql.SQLException;
import java.util.concurrent.TimeoutException;
import java.util.TooManyListenersException;
import javax.xml.transform.TransformerException;
import java.lang.instrument.UnmodifiableClassException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.security.auth.callback.UnsupportedCallbackException;
import java.awt.datatransfer.UnsupportedFlavorException;
import javax.swing.UnsupportedLookAndFeelException;
import javax.xml.crypto.URIReferenceException;
import java.net.URISyntaxException;
import javax.transaction.xa.XAException;
import com.sun.org.apache.xerces.internal.xni.parser.XMLParseException;
import javax.xml.crypto.dsig.XMLSignatureException;
import javax.xml.stream.XMLStreamException;
import javax.xml.xpath.XPathException;

public class CheckedExceptions {


    public void alreadyBoundException() throws AlreadyBoundException {
        throw new AlreadyBoundException("Already Bound");
    }

    public void awtException() throws AWTException {
        throw new AWTException("AWT error");
    }

    public void backingStoreException() throws BackingStoreException {
        throw new BackingStoreException("Backing store error");
    }

    public void badAttributeValueExpException() throws BadAttributeValueExpException {
        throw new BadAttributeValueExpException("Bad attribute");
    }

    public void badBinaryOpValueExpException() throws BadBinaryOpValueExpException {
        throw new BadBinaryOpValueExpException(null);
    }

    public void badLocationException() throws BadLocationException {
        throw new BadLocationException("Bad location", 0);
    }

    public void badStringOperationException() throws BadStringOperationException {
        throw new BadStringOperationException("Bad string operation");
    }

    public void brokenBarrierException() throws BrokenBarrierException {
        throw new BrokenBarrierException();
    }

    public void certificateException() throws CertificateException {
        throw new CertificateException("Certificate error");
    }

    public void cloneNotSupportedException() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Clone not supported");
    }

    public void dataFormatException() throws DataFormatException {
        throw new DataFormatException("Data format issue");
    }

    public void datatypeConfigurationException() throws DatatypeConfigurationException {
        throw new DatatypeConfigurationException("Datatype config error");
    }

    public void destroyFailedException() throws DestroyFailedException {
        throw new DestroyFailedException("Destroy failed");
    }

    public void executionException() throws ExecutionException {
        throw new ExecutionException("Execution failed", new Throwable());
    }

    public void expandVetoException() throws ExpandVetoException {
        throw new ExpandVetoException(null);
    }

    public void fontFormatException() throws FontFormatException {
        throw new FontFormatException("Font format error");
    }

    public void generalSecurityException() throws GeneralSecurityException {
        throw new GeneralSecurityException("Security issue");
    }

    public void gssException() throws GSSException {
        throw new GSSException(GSSException.DEFECTIVE_TOKEN);
    }

    public void illegalClassFormatException() throws IllegalClassFormatException {
        throw new IllegalClassFormatException();
    }

    public void introspectionException() throws IntrospectionException {
        throw new IntrospectionException("Introspection error");
    }

    public void invalidMidiDataException() throws InvalidMidiDataException {
        throw new InvalidMidiDataException();
    }

    public void invalidPreferencesFormatException() throws InvalidPreferencesFormatException {
        throw new InvalidPreferencesFormatException("Invalid prefs", null);
    }

    public void invalidTargetObjectTypeException() throws InvalidTargetObjectTypeException {
        throw new InvalidTargetObjectTypeException("Invalid target");
    }

    public void ioException() throws IOException {
        throw new IOException("IO error");
    }

    public void jmException() throws JMException {
        throw new JMException("Management error");
    }

    public void keySelectorException() throws KeySelectorException {
        throw new KeySelectorException("Key selection error");
    }

    public void lambdaConversionException() throws LambdaConversionException {
        throw new LambdaConversionException("Lambda issue");
    }

    public void lineUnavailableException() throws LineUnavailableException {
        throw new LineUnavailableException("Line unavailable");
    }


    public void midiUnavailableException() throws MidiUnavailableException {
        throw new MidiUnavailableException("MIDI unavailable");
    }


    public void namingException() throws NamingException {
        throw new NamingException("Naming error");
    }

    public void noninvertibleTransformException() throws NoninvertibleTransformException {
        throw new NoninvertibleTransformException("Transform error");
    }

    public void notBoundException() throws NotBoundException {
        throw new NotBoundException("Not bound");
    }

    public void parseException() throws ParseException {
        throw new ParseException("Parse error", 0);
    }

    public void parserConfigurationException() throws ParserConfigurationException {
        throw new ParserConfigurationException("Parser config error");
    }

    public void printerException() throws PrinterException {
        throw new PrinterException("Printer issue");
    }

    public void printException() throws PrintException {
        throw new PrintException("Print issue");
    }

    public void privilegedActionException() throws PrivilegedActionException {
        throw new PrivilegedActionException(new Exception("Privileged error"));
    }

    public void propertyVetoException() throws PropertyVetoException {
        throw new PropertyVetoException("Property veto", null);
    }

    public void reflectiveOperationException() throws ReflectiveOperationException {
        throw new ReflectiveOperationException("Reflective op error");
    }

    public void refreshFailedException() throws RefreshFailedException {
        throw new RefreshFailedException("Refresh failed");
    }

    public void saxException() throws SAXException {
        throw new SAXException("SAX issue");
    }

    public void scriptException() throws ScriptException {
        throw new ScriptException("Script error");
    }

    public void serverNotActiveException() throws ServerNotActiveException {
        throw new ServerNotActiveException("Server not active");
    }


    public void sqlException() throws SQLException {
        throw new SQLException("SQL error");
    }

    public void timeoutException() throws TimeoutException {
        throw new TimeoutException("Timeout");
    }

    public void tooManyListenersException() throws TooManyListenersException {
        throw new TooManyListenersException("Too many listeners");
    }

    public void transformerException() throws TransformerException {
        throw new TransformerException("Transform error");
    }

    public void unmodifiableClassException() throws UnmodifiableClassException {
        throw new UnmodifiableClassException();
    }

    public void unsupportedAudioFileException() throws UnsupportedAudioFileException {
        throw new UnsupportedAudioFileException();
    }

    public void unsupportedCallbackException() throws UnsupportedCallbackException {
        throw new UnsupportedCallbackException(null);
    }

    public void unsupportedFlavorException() throws UnsupportedFlavorException {
        throw new UnsupportedFlavorException(null);
    }

    public void unsupportedLookAndFeelException() throws UnsupportedLookAndFeelException {
        throw new UnsupportedLookAndFeelException("Look and feel not supported");
    }

    public void uriReferenceException() throws URIReferenceException {
        throw new URIReferenceException("URI ref error", null);
    }

    public void uriSyntaxException() throws URISyntaxException {
        throw new URISyntaxException("uri", "invalid syntax");
    }

    public void xaException() throws XAException {
        throw new XAException("XA Error");
    }

    public void xmlParseException() throws XMLParseException {
        throw new XMLParseException(null, null);
    }

    public void xmlSignatureException() throws XMLSignatureException {
        throw new XMLSignatureException("XML signature issue");
    }

    public void xmlStreamException() throws XMLStreamException {
        throw new XMLStreamException("XML stream issue");
    }

    public void xPathException() throws XPathException {
        throw new XPathException("XPath error");
    }

    }

