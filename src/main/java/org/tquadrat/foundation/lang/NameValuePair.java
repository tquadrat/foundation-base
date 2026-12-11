/*
 * ============================================================================
 *  Copyright © 2002-2026 by Thomas Thrien.
 *  All Rights Reserved.
 * ============================================================================
 *  Licensed to the public under the agreements of the GNU Lesser General Public
 *  License, version 3.0 (the "License"). You may obtain a copy of the License at
 *
 *       http://www.gnu.org/licenses/lgpl.html
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 *  WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 *  License for the specific language governing permissions and limitations
 *  under the License.
 */

package org.tquadrat.foundation.lang;

import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;
import static org.tquadrat.foundation.lang.Objects.requireNotBlankArgument;

import java.util.Map;
import java.util.Map.Entry;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;

/**
 *  <p>{@summary An implementation of a name-value-pair.}</p>
 *
 *  @param  <V> The type of the value.
 *  @param  name    The name; may not be {@null}, and it may not be
 *      empty or blank.
 *  @param  value   The value; can be {@null}.
 *
 *  @version $Id: NameValuePair.java 1318 2026-12-03 11:21:34Z tquadrat $
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @UMLGraph.link
 *  @since 0.1.0
 */
@ClassVersion( sourceVersion = "$Id: NameValuePair.java 1318 2026-12-03 11:21:34Z tquadrat $" )
@API( status = STABLE, since = "0.1.0" )
public record NameValuePair<V>( String name, V value )
{
        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  name    The name; may not be {@null}, and it may not be
     *      empty or blank.
     *  @param  value   The value; can be {@null}.
     */
    public NameValuePair
    {
        requireNotBlankArgument( name, "name" );
    }   //  NameValuePair()

    /**
     *  Creates a new instance of {@class} from the given
     *  {@link java.util.Map.Entry}
     *  instance.
     *
     *  @param  entry   The entry.
     */
    public NameValuePair( final Entry<String, ? extends V> entry )
    {
        this( requireNonNullArgument( entry, "entry" ).getKey(), entry.getValue() );
    }   //  NameValuePair()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Returns this instance of {@class} as an instance of
     *  {@link Entry}.}
     *  The name is the
     *  {@link Entry#getKey() key},
     *  the value of the pair is the
     *  {@link Entry#getValue() value of the entry}.</p>
     *  <p>The method
     *  {@link Entry#setValue(Object)}
     *  is not implemented and will throw an exception when called.</p>
     *
     *  @return A reference to this instance as an {@code Entry}.
     */
    public final Map.Entry<String,V> asEntry()
    {
        @SuppressWarnings( "AnonymousInnerClass" )
        final var retValue = new Entry<String,V>()
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final String getKey() { return name(); }

            /**
             *  {@inheritDoc}
             */
            @Override
            public final V getValue() { return value(); }

            /**
             *  {@inheritDoc}
             */
            @Override
            public final V setValue( final V ignored ) { throw new UnsupportedOperationException( "setValue()" ); }
        };

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  asEntry()

    /**
     *  <p>{@summary Creates a new instance of {@class} that takes the name
     *  from this instance and assigns the given new value.}</p>
     *
     *  @param  newValue    The new value; may be {@null}.
     *  @return The new instance.
     */
    public final NameValuePair<V> newValue(final V newValue ) { return new NameValuePair<>( name, newValue ); }

    /**
     *  <p>{@summary Returns this instance as an instance of
     *  {@link Pair}.} This is an independent new instance that copies the
     *  attributes.</p>
     *
     *  @return The {@code Pair} instance.
     */
    public final Pair<String,V> toPair()
    {
        final var retValue = new Pair<>( name(), value() );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  toPair()
}
//  record NameValuePair

/*
 *  End of File
 */