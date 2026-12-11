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

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;

/**
 *  <p>{@summary A functional interface whose
 *  {@link #evaluate()}
 *  method return a {@code boolean} and can throw an
 *  {@link Exception}
 *  in case of an error}.</p>
 *
 *  @version $Id: Constraint.java 1317 2026-12-03 10:30:24Z tquadrat $
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @since 0.4.1
 *
 *  @UMLGraph.link
 *
 *  @see java.util.function.Predicate
 */
@SuppressWarnings( "ProhibitedExceptionDeclared" )
@FunctionalInterface
@ClassVersion( sourceVersion = "$Id: Constraint.java 1317 2026-12-03 10:30:24Z tquadrat $" )
@API( status = STABLE, since = "0.4.1" )
public interface Constraint
{
        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary The operation.}</p>
     *
     *  @return The operation's result.
     *
     * @throws Exception Something went wrong.
     */
    @SuppressWarnings( "BooleanMethodNameMustStartWithQuestion" )
    public boolean evaluate() throws Exception;

    /**
     *  <p>{@summary Returns a composed constraint that represents a
     *  short-circuiting logical AND of this constraint and another.}  When
     *  evaluating the composed constraint, if this constraint is {@false},
     *  then the {@code other} constraint is not evaluated.</p>
     *  <p>Any exceptions thrown during evaluation of either constraint are
     *  relayed to the caller; if evaluation of this constraint throws an
     *  exception, the {@code other} constraint will not be evaluated.</p>
     *
     *  @param  other   A constraint that will be logically-ANDed with this
     *      constraint.
     *  @return A composed constraint that represents the short-circuiting
     *      logical AND of this constraint and the {@code other} constraint.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public default Constraint and( final Constraint other )
    {
        requireNonNullArgument( other, "other" );
        final Constraint retValue = () -> evaluate() && other.evaluate();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  and()

    /**
     *  <p>{@summary Returns a constraint that represents the logical negation
     *  of this constraint.}</p>
     *
     *  @return A constraint that represents the logical negation of this
     *      constraint.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public default Constraint negate()
    {
        final Constraint retValue = () -> !evaluate();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  negate()

    /**
     *  <p>{@summary Returns a composed constraint that represents a
     *  short-circuiting logical OR of this constraint and another.}  When
     *  evaluating the composed constraint, if this constraint is {@true}, then
     *  the {@code other} constraint is not evaluated.</p>
     *  <p>Any exceptions thrown during evaluation of either constraint are
     *  relayed to the caller; if evaluation of this constraint throws an
     *  exception, the {@code other} constraint will not be evaluated.</p>
     *
     *  @param  other   A constraint that will be logically-ORed with this
     *      constraint.
     *  @return A composed constraint that represents the short-circuiting
     *      logical OR of this constraint and the {@code other} constraint.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    @SuppressWarnings( "NewMethodNamingConvention" )
    public default Constraint or( final Constraint other )
    {
        requireNonNullArgument( other, "other" );
        final Constraint retValue = () -> evaluate() || other.evaluate();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  or()

    /**
     *  {@summary Returns a constraint that is the negation of the supplied
     *  constraint.} This is accomplished by returning result of calling
     *  {@link #negate() target.negate()}.
     *
     *  @param target  The constraint to negate.
     *  @return A constraint that negates the results of the supplied
     *      constraint.
     *
     *  @since 0.25.17
     */
    @API( status = STABLE, since = "0.25.17" )
    public static Constraint not( final Constraint target )
    {
        final var retValue = requireNonNullArgument( target, "target" ).negate();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  not()
}
//  interface Constraint

/*
 *  End of File
 */