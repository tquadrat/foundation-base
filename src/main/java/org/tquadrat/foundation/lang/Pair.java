/*
 * ============================================================================
 *  Copyright © 2002-2025 by Thomas Thrien.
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

import java.util.Map;
import java.util.Map.Entry;
import java.util.function.BiFunction;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;

/**
 *  <p>{@summary The implementation of a tupel.}</p>
 *  <p>Both values are allowed to be {@null}.</p>
 *
 *  @param  <L> The type for the left value.
 *  @param  <R> The type for the right value.
 *  @param  left    The left value of the pair.
 *  @param  right   The right value of the pair.
 *
 *  @version $Id: Pair.java 1337 2026-12-13 16:04:22Z tquadrat $
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @UMLGraph.link
 *  @since 0.1.0
 */
@SuppressWarnings( "NewClassNamingConvention" )
@ClassVersion( sourceVersion = "$Id: Pair.java 1337 2026-12-13 16:04:22Z tquadrat $" )
@API( status = STABLE, since = "0.1.0" )
public record Pair<L,R>( L left, R right )
{
        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Returns this instance of {@class} as an instance of
     *  {@link Entry}.}
     *  The left value is the
     *  {@link Entry#getKey() key},
     *  the right value is the
     *  {@link Entry#getValue() value}.</p>
     *  <p>The method
     *  {@link Entry#setValue(Object)}
     *  is not implemented and will throw an exception when called.</p>
     *
     *  @return A reference to this instance as an {@code Entry}.
     */
    public final Map.Entry<L,R> asEntry()
    {
        @SuppressWarnings( "AnonymousInnerClass" )
        final var retValue = new Entry<L,R>()
        {
            /**
             *  {@inheritDoc}
             */
            @Override
            public final L getKey() { return left(); }

            /**
             *  {@inheritDoc}
             */
            @Override
            public final R getValue() { return right(); }

            /**
             *  {@inheritDoc}
             */
            @Override
            public final R setValue( final R value ) { throw new UnsupportedOperationException( "setValue()" ); }
        };

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  asEntry()

    /**
     *  <p>{@summary Creates a new instance of {@class} with the right value
     *  from this one and the given new left value.}</p>
     *
     *  @param  newLeft The new left value; can be {@null}.
     *  @return A new instance of {@class}.
     */
    public final Pair<L,R> left( final L newLeft ) { return new Pair<>( newLeft, right ); }

    /**
     *  <p>{@summary Combines the two parts of the pair to something new.}</p>
     *
     *  @param  <C> The result of the combination.
     *  @param  mapper  The mapper function.
     *  @return The result of the combination.
     *
     *  @since "0.25.17"
     */
    @API( status = STABLE, since = "0.25.17" )
    public final <C> C map( final BiFunction<? super L,? super R,C> mapper )
    {
        final var retValue = mapper.apply( left, right );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  map()

    /**
     *  <p>{@summary Creates a new instance of {@class} with the left value
     *  from this one and the given new right value.}</p>
     *
     *  @param  newRight The new right value; can be {@null}.
     *  @return A new instance of {@class}.
     */
    public final Pair<L,R> right(final R newRight ) { return new Pair<>( left, newRight ); }
}
//  record Pair

/*
 *  End of File
 */