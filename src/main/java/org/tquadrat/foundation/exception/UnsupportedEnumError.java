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

package org.tquadrat.foundation.exception;

import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;
import static org.tquadrat.foundation.lang.Objects.requireNotBlankArgument;

import java.io.Serial;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;

/**
 *  <p>{@summary This is a specialised implementation for
 *  {@link Error}
 *  that is to be thrown especially from the {@code default} branch of a
 *  {@code switch} statement that uses an {@code enum} type as selector.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: UnsupportedEnumError.java 1305 2026-11-25 13:51:50Z tquadrat $
 *  @since 0.0.5
 *
 *  @UMLGraph.link
 */
@ClassVersion( sourceVersion = "$Id: UnsupportedEnumError.java 1305 2026-11-25 13:51:50Z tquadrat $" )
@API( status = STABLE, since = "0.0.5" )
public final class UnsupportedEnumError extends Error
{
        /*------------------------*\
    ====** Static Initialisations **===========================================
        \*------------------------*/
    /**
     *  The serial version UID for objects of this class: {@value}.
     *
     *  @hidden
     */
    @Serial
    private static final long serialVersionUID = 1174360235354917591L;

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param <T>  The type of the enum.
     *  @param  value   The unsupported value.
     */
    @SuppressWarnings( "unchecked" )
    public <T extends Enum<T>> UnsupportedEnumError( final T value )
    {
        this( (Class<T>) requireNonNullArgument( value, "value" ).getClass(), value.name() );
    }   //  UnsupportedEnumError()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  type    The class of the enum.
     *  @param  value   The name of the unsupported value; see
     *      {@link Enum#name()}.
     */
    public UnsupportedEnumError( final Class<? extends Enum<?>> type, final String value )
    {
        super( """
            The value "%2$s" of enum class "%1$s" is not supported\
            """.formatted( requireNonNullArgument( type, "type" ).getName(), requireNotBlankArgument( value, "value" ) ) );
    }   //  UnsupportedEnumError()
}
//  class UnsupportedEnumError

/*
 *  End of File
 */