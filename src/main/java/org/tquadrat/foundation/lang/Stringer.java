/*
 * ============================================================================
 * Copyright © 2002-2026 by Thomas Thrien.
 * All Rights Reserved.
 * ============================================================================
 *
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

import static java.lang.String.format;
import static java.util.function.Function.identity;
import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.lang.CommonConstants.NULL_STRING;
import static org.tquadrat.foundation.lang.Objects.isNull;
import static org.tquadrat.foundation.lang.Objects.nonNull;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;

import java.io.File;
import java.net.URL;
import java.util.Formattable;
import java.util.Optional;
import java.util.function.Function;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;

/**
 *  <p>{@summary This interface defines a method to compose a String
 *  representation from arbitrary objects.}</p>
 *  <p>It will also provide several convenience implementations for the
 *  interface that can be used with special argument types. Currently, these
 *  are</p>
 *  <ul>
 *  <li>{@link #OBJECT_STRINGER}
 *  as a catch-all</li>
 *  <li>{@link #BASE_STRINGER}
 *  when the output of the default implementation of
 *  {@link Object#toString()}
 *  is desired even when a more sophisticated implementation of
 *  {@code toString()} is available</li>
 *  <li>{@link #OBJECTCLASS_STRINGER}
 *  when only the object's class should be returned instead of its
 *  contents/value.</li>
 *  <li>{@link #CLASS_STRINGER}
 *  for instances of
 *  {@link Class}</li>
 *  <li>{@link #FILEOBJECT_STRINGER}
 *  for instances of
 *  {@link File}</li>
 *  <li>{@link #OPTIONAL_STRINGER}
 *  for instances of
 *  {@link Optional}</li>
 *  <li>{@link #STRING_STRINGER}
 *  for instances of
 *  {@link String}</li>
 *  <li>{@link #URL_STRINGER}
 *  for instances of
 *  {@link URL}
 *  (There is no {@code URI_STRINGER} as
 *  {@link java.net.URI URI}
 *  provides a sufficient implementation of
 *  {@link Object#toString()})</li>
 *  </ul>
 *  <p>There are no explicit stringers for the classes from the
 *  {@link java.time}
 *  package as instances of these classes have sufficient implementations of
 *  {@link Object#toString()}
 *  and are therefore already well covered by
 *  {@link #OBJECT_STRINGER}. Same is true for the class
 *  {@link java.nio.file.Path}.</p>
 *  <p>This is a functional interface whose functional method is
 *  {@link #toString(Object)}.</p>
 *
 *  @note The method {@code toString(Object)} will <i>never</i> return
 *      {@null}; if called with a {@null} argument, it will return
 *      the String &quot;null&quot;.<br>
 *      This is different to the behaviour of the {@code toString(Object)}
 *      method of an implementation of {@code StringConverter} that returns
 *      {@null} for a {@null} argument.
 *
 *  @see org.tquadrat.foundation.lang.StringConverter#toString(Object)
 *  @see CommonConstants#NULL_STRING
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: Stringer.java 1316 2026-12-03 08:03:00Z tquadrat $
 *  @since 0.1.0
 *
 *  @UMLGraph.link
 *
 *  @param  <T> The type of the argument value.
 */
@ClassVersion( sourceVersion = "$Id: Stringer.java 1316 2026-12-03 08:03:00Z tquadrat $" )
@FunctionalInterface
@API( status = STABLE, since = "0.1.0" )
public interface Stringer<T>
{
        /*-----------*\
    ====** Constants **========================================================
        \*-----------*/
    /**
     *  <p>{@summary An implementation of
     *  {@link Stringer}
     *  that produces an output that looks like that from the default
     *  implementation of
     *  {@link Object#toString()}}:
     *  it returns</p>
     *  <div class="source-container"><pre>o.getClass().getName() + "@" + Integer.toHexString( o.hashCode() );</pre></div>
     */
    @API( status = STABLE, since = "0.0.7" )
    public static final Stringer<? super Object> BASE_STRINGER = o -> isNull( o ) ? NULL_STRING : "%s@%x".formatted( o.getClass().getName(), o.hashCode() );

    /**
     *  <p>{@summary An implementation of
     *  {@link Stringer}
     *  for {@code byte} arrays.}</p>
     *  <p>The result looks like this:</p>
     *  <pre><code>byte [&lt;<i>length</i>&gt;]</code></pre>
     *  <p>where <code><i>length</i></code> is the array length of the given
     *  argument.</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final Stringer<byte []> BYTEARRAY_STRINGER = a -> isNull( a ) ? NULL_STRING : "byte [%d]".formatted( a.length );

    /**
     *  <p>{@summary An implementation of
     *  {@link Stringer}
     *  for instances of
     *  {@link Class}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final Stringer<Class<?>> CLASS_STRINGER = e -> isNull( e ) ? NULL_STRING : e.getName();

    /**
     *  <p>{@summary A generic
     *  {@link Stringer}
     *  implementation that delegates to
     *  {@link Objects#toString(Object)}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final Stringer<Object> DEFAULT_STRINGER = o -> isNull( o ) ? NULL_STRING : o.toString();

    /**
     *  <p>{@summary An implementation of
     *  {@link Stringer}
     *  for instances of
     *  {@link File}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final Stringer<File> FILEOBJECT_STRINGER = file -> isNull( file ) ? NULL_STRING : file.getAbsolutePath();

    /**
     *  <p>{@summary A
     *  {@link Stringer}
     *  implementation that calls
     *  {@link String#format(String, Object...) String.format( "%s", o )}
     *  for an object {@code o} if that implements the interface
     *  {@link Formattable}.}
     *  Otherwise this implementation delegates to
     *  {@link Objects#toString(Object)}.</p>
     *
     *  @see #DEFAULT_STRINGER
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final Stringer<? super Object> OBJECT_STRINGER = o -> o instanceof Formattable ? format( "%s", o ) : Objects.toString( o );

    /**
     *  <p>{@summary An implementation of
     *  {@link Stringer}
     *  that returns the name of the object's class instead of a representation
     *  of the object's value.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final Stringer<? super Object> OBJECTCLASS_STRINGER = o -> isNull( o ) ? NULL_STRING : o.getClass().getName();

    /**
     *  <p>{@summary An implementation of
     *  {@link Stringer}
     *  for instances of
     *  {@link Optional}.}</p>
     *  <p>It returns basically the result of
     *  {@link Objects#toString(Object,String)}
     *  with the value of the {@code Optional} and the text
     *  &quot;{@code [empty]}&quot; as the {@code nullDefault} arguments.</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final Stringer<Optional<?>> OPTIONAL_STRINGER = o -> isNull( o ) ? NULL_STRING : "Optional: %s".formatted( o.map( v -> "%s = %s".formatted( v.getClass().getName(), OBJECT_STRINGER.toString( v ) ) ).orElse( "[empty]" ) );

    /**
     *  <p>{@summary An implementation for
     *  {@link Stringer}
     *  for instances of
     *  {@link String}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final Stringer<String> STRING_STRINGER = wrapFunction( identity() );

    /**
     *  <p>{@summary An implementation for
     *  {@link Stringer}
     *  for instances of
     *  {@link URL}.}</p>
     */
    @API( status = STABLE, since = "0.0.5" )
    public static final Stringer<URL> URL_STRINGER = u -> isNull( u ) ? NULL_STRING : u.toExternalForm();

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Returns the given {@code Stringer} as an instance of
     *  {@link Function}.}</p>
     *
     *  @param  <A> The type of the input for the stringer.
     *  @param  stringer    The instance to wrap.
     *  @return The function.
     */
    @SuppressWarnings( "StaticMethodOnlyUsedInOneClass" )
    @API( status = STABLE, since = "0.0.5" )
    public static <A> Function<A,String> asFunction( final Stringer<? super A> stringer )
    {
        final var retValue = (Function<A,String>) stringer.toFunction();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  asFunction()

    /**
     *  <p>{@summary Creates a {@code Stringer} for the given instance of
     *  {@link StringConverter}.}</p>
     *  <p>A String converter cannot be used directly as a {@code Stringer}
     *  because {@code Stringer}'s
     *  {@link #toString(Object) toString()}
     *  method will never return {@null} (in case the argument is
     *  {@null}, it returns the
     *  {@link CommonConstants#NULL_STRING NULL_STRING}),
     *  while
     *  {@link StringConverter#toString(Object) StringConverter.toString()}
     *  returns {@null} for a {@null} argument.</p>
     *
     *  @param  <A> The type of the input for the stringer.
     *  @param  stringConverter The {@code StringConverter} instance.
     *  @return The {@code Stringer}.
     */
    @API( status = STABLE, since = "0.0.7" )
    public static <A> Stringer<A> fromStringConverter( final StringConverter<? super A> stringConverter )
    {
        final var sc = requireNonNullArgument( stringConverter, "stringConverter" );
        final var retValue = (Stringer<A>) a -> nonNull( a ) ? sc.toString( a ) : NULL_STRING;

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  fromStringConverter()

    /**
     *  <p>{@summary Returns this {@code Stringer} instance as an instance of
     *  {@link Function}.}</p>
     *
     *  @return The function.
     */
    @API( status = STABLE, since = "0.0.7" )
    public default Function<T,String> toFunction()
    {
        final var retValue = (Function<T,String>) this::toString;

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  toFunction()

    /**
     *  <p>{@summary Returns a String representation of the given argument, or
     *  {@link CommonConstants#NULL_STRING "null"}
     *  if the given {@code value} is {@null}.}</p>
     *
     *  @param  value   The value.
     *  @return The String representation.
     */
    public String toString( final T value );

    /**
     *  <p>{@summary Wraps a function that returns a String to an argument
     *  stringer.}</p>
     *
     *  @param  <A> The type of the input for the function.
     *  @param function The function to wrap.
     *  @return The argument stringer that wraps the function.
     */
    @API( status = STABLE, since = "0.0.7" )
    public static <A> Stringer<A> wrapFunction( final Function<? super A, String> function )
    {
        final var retValue = (Stringer<A>) requireNonNullArgument( function, "function" )::apply;

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  wrapFunction()
}
//  interface Stringer

/*
 *  End of File
 */