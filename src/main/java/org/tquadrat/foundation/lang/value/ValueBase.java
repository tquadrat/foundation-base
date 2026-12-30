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

package org.tquadrat.foundation.lang.value;

import static java.lang.String.format;
import static java.util.Locale.ROOT;
import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.lang.Objects.hash;
import static org.tquadrat.foundation.lang.Objects.mapFromNull;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;
import static org.tquadrat.foundation.lang.Objects.requireNotBlankArgument;

import java.io.Serial;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.util.function.BiPredicate;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.UnlikelyExceptionError;

/**
 *  <p>{@summary An abstract base implementation for the interface
 *  {@link DimensionedValue}
 *  that is intended as the base for concrete implementations of value
 *  types.}</p>
 *  <p>The {@code validator} argument of the constructors is an instance of
 *  {@link BiPredicate}
 *  that takes the
 *  {@linkplain Dimension unit}
 *  with that the instance is initialised, and the value, converted to the base
 *  unit. It returns {@true} if the given combination is valid, otherwise
 *  it returns {@false}.</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: ValueBase.java 1364 2026-12-28 22:35:35Z tquadrat $
 *  @since 0.25.1
 *
 *  @param  <D> The dimension.
 *  @param  <I> The implementing type.
 *
 *  @UMLGraph.link
 */
@SuppressWarnings( {"SerializableDeserializableClassInSecureContext", "ClassNamePrefixedWithPackageName"} )
@ClassVersion( sourceVersion = "$Id: ValueBase.java 1364 2026-12-28 22:35:35Z tquadrat $" )
@API( status = STABLE, since = "0.25.1" )
public abstract non-sealed class ValueBase<D extends Dimension, I extends DimensionedValue<D>> implements DimensionedValue<D>
{
        /*-----------*\
    ====** Constants **========================================================
        \*-----------*/
    /**
     *  <p>{@summary The default validator.}</p>
     */
    protected static final BiPredicate<? extends Dimension,BigDecimal> DEFAULT_VALIDATOR = ( _, _ ) -> true;

        /*------------*\
    ====** Attributes **=======================================================
        \*------------*/
    /**
     *  <p>{@summary The unit for the value.}</p>
     *
     *  @serial
     */
    private final D m_Unit;

    /**
     *  <p>{@summary The validation function.}</p>
     *
     *  @serial
     */
    private final BiPredicate<D,BigDecimal> m_Validator;

    /**
     *  <p>{@summary The numerical value for this instance.}</p>
     *
     *  @serial
     */
    private final BigDecimal m_Value;

        /*------------------------*\
    ====** Static Initialisations **===========================================
        \*------------------------*/
    /**
     *  <p>{@summary The serial version UID for objects of this class:
     *  {@value}.}</p>
     *
     *  @hidden
     */
    @Serial
    private static final long serialVersionUID = -2075489505691464486L;

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  unit   The unit.
     *  @param  value   The value.
     *  @param  validator   The validator function; can be {@null}.
     */
    protected ValueBase( final D unit, final BigDecimal value, final BiPredicate<D,BigDecimal> validator )
    {
        requireNonNullArgument( value, "value" );
        m_Unit = requireNonNullArgument( unit, "unit" );
        final var conversion = m_Unit.toBase();
        //noinspection unchecked
        m_Validator = (BiPredicate<D,BigDecimal>) mapFromNull( validator, DEFAULT_VALIDATOR );
        final var converted = conversion.apply( value );
        m_Value = validate( converted ).stripTrailingZeros();
    }   //  ValueBase()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  other   Another instance of {@class}.
     *  @param  unit   The unit for the new instance; if {@null}, the unit from
     *      the provided instance is taken.
     */
    protected ValueBase( final ValueBase<D,I> other, final D unit )
    {
        m_Value = requireNonNullArgument( other, "other" ).baseValue();
        m_Unit = mapFromNull( unit, other.getUnit() );
        m_Validator = other.m_Validator;
    }   //  ValueBase()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  unit   The unit.
     *  @param  value   The value; it must be possible to parse the given
     *      String into a
     *      {@link BigDecimal}.
     *  @param  validator   The validator function.
     *  @throws NumberFormatException   The provided value cannot be converted
     *      into a {@code BigDecimal}.
     */
    protected ValueBase( final D unit, final String value, final BiPredicate<D,BigDecimal> validator ) throws NumberFormatException
    {
        this( unit, new BigDecimal( requireNotBlankArgument( value, "value" ), CALCULATION_MATH_CONTEXT ), validator );
    }   //  ValueBase()

    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  <N> The type of {@code value}.
     *  @param  unit   The unit.
     *  @param  value   The value.
     *  @param  validator   The validator function.
     */
    protected <N extends Number> ValueBase( final D unit, final N value, final BiPredicate<D,BigDecimal> validator )
    {
        this( unit, BigDecimal.valueOf( requireNonNullArgument( value, "value" ).doubleValue() ), validator );
    }   //  ValueBase()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    public final BigDecimal baseValue()
    {
        final var retValue = m_Value.setScale( VALUE_SCALE, ROUNDING_MODE );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  baseValue()

    /**
     *  {@inheritDoc}
     */
    @Override
    public I clone()
    {
        final I retValue;
        try
        {
            @SuppressWarnings( "unchecked" )
            final var clone = (I) super.clone();
            retValue = clone;
        }
        catch( final CloneNotSupportedException e )
        {
            throw new UnlikelyExceptionError( e );
        }

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  clone()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final BigDecimal convert( final D unit )
    {
        final var conversion = requireNonNullArgument( unit, "unit" ).fromBase().andThen( v -> v.setScale( VALUE_SCALE, ROUNDING_MODE ) );
        final var retValue = conversion.apply( m_Value ).stripTrailingZeros();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  convert()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final I copy()
    {
        final var retValue = clone();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  copy()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final I copy( final D unit )
    {
        @SuppressWarnings( "unchecked" )
        final var retValue = (I) newInstance( this, unit );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  copy()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final DimensionedValue<D> divide( final BigDecimal divisor )
    {
        if( requireNonNullArgument( divisor, "divisor" ).signum() == 0 ) throw new IllegalArgumentException( """
            Argument "divisor" is 0\
            """ );
        final var conversion = m_Unit.fromBase();
        final var value = conversion.apply( m_Value );
        final var retValue = newInstance( m_Unit, value.divide( divisor, CALCULATION_MATH_CONTEXT ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  divide()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final boolean equals( final Object obj )
    {
        var retValue = this == obj;
        if( !retValue && (obj instanceof final ValueBase<?,?> other ) )
        {
            if( baseUnit() == other.baseUnit() )
            {
                retValue = baseValue().round( ROUNDING_MATH_CONTEXT ).compareTo( other.baseValue().round( ROUNDING_MATH_CONTEXT ) ) == 0;
            }
        }

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  equals()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final D getUnit() { return m_Unit; }

    /**
     *  {@inheritDoc}
     */
    @Override
    public final int hashCode() { return hash( baseValue(), baseUnit() ); }

    /**
     *  {@inheritDoc}
     */
    @Override
    public final DimensionedValue<D> multiply( final BigDecimal multiplicand )
    {
        final var conversion = m_Unit.fromBase();
        final var value = conversion.apply( m_Value );
        final var retValue = newInstance( m_Unit, value.multiply( requireNonNullArgument( multiplicand, "multiplicand" ), CALCULATION_MATH_CONTEXT ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  multiply()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final DimensionedValue<D> newInstance( final D dimension, final BigDecimal value )
    {
        final DimensionedValue<D> retValue;

        try
        {
            //---* Let's get the constructor *---------------------------------
            @SuppressWarnings( "rawtypes" )
            final Constructor constructor;
            if( requireNonNullArgument( dimension, "dimension" ) instanceof final Enum<?> enumConstant )
            {
                final var enumClass = enumConstant.getDeclaringClass();
                constructor = getClass().getConstructor( enumClass, BigDecimal.class );
            }
            else
            {
                throw new IllegalArgumentException( "Invalid type for 'dimension': %s".formatted( dimension.getClass().getName() ) );
            }

            //---* Create the new value *--------------------------------------
            //noinspection unchecked,JavaReflectionInvocation
            retValue = (DimensionedValue<D>) constructor.newInstance( dimension, requireNonNullArgument( value, "value" ) );
        }
        catch( final NoSuchMethodException | SecurityException | InstantiationException | IllegalAccessException | InvocationTargetException e )
        {
            throw new UnlikelyExceptionError( e );
        }

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  newInstance()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final DimensionedValue<D> newInstance( final DimensionedValue<D> other, final D dimension )
    {
        final DimensionedValue<D> retValue;

        try
        {
            //---* Let's get the constructor *---------------------------------
            @SuppressWarnings( "rawtypes" )
            final Constructor constructor;
            if( requireNonNullArgument( dimension, "dimension" ) instanceof final Enum<?> enumConstant )
            {
                final var enumClass = enumConstant.getDeclaringClass();
                constructor = getClass().getDeclaredConstructor( requireNonNullArgument( other, "other" ).getClass(), enumClass );
                constructor.setAccessible( true );
            }
            else
            {
                throw new IllegalArgumentException( """
                    Invalid type for "dimension": %s
                    """.formatted( dimension.getClass().getName() ) );
            }

            //---* Create the new value *--------------------------------------
            //noinspection unchecked,JavaReflectionInvocation
            retValue = (DimensionedValue<D>) constructor.newInstance( other, dimension );
        }
        catch( final NoSuchMethodException | SecurityException | InstantiationException | IllegalAccessException | InvocationTargetException e )
        {
            throw new UnlikelyExceptionError( e );
        }

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  newInstance()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final I setUnit( final D dimension )
    {
        final var retValue = copy( dimension );

        //---* Done *-----------------------------------------------------
        return retValue;
    }   //  setUnit()

    /**
     *  {@inheritDoc}
     */
    @API( status = STABLE, since = "0.25.18" )
    @SuppressWarnings( "InstanceofThis" )
    @Override
    public final int signum()
    {
        /*
         * A dimension with a linear conversion can use the base value
         * directly, while the value must be calculated first before applying
         * the signum function if the conversion is non-linear, as for
         * temperatures.
         */
        final var effectiveValue = this instanceof DimensionWithLinearConversion
            ? m_Value
            : value();
        final var retValue = effectiveValue.signum();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  signum()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final DimensionedValue<D> sum( final D unit, final DimensionedValue<D> summand )
    {
        final var retValue = newInstance( sum( summand ), unit );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  sum()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final DimensionedValue<D> sum( final DimensionedValue<D> summand )
    {
        final var newValue = m_Value.add( ((ValueBase<D,I>) requireNonNullArgument( summand, "summand" )).m_Value, CALCULATION_MATH_CONTEXT );
        final var retValue = newInstance( baseUnit(), newValue );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   // sum()

    /**
     *  {@inheritDoc}
     */
    @SuppressWarnings( "CallToNumericToString" )
    @Override
    public final String toString() { return format( ROOT, "%s %s", convert( m_Unit ).toString(), m_Unit.unitSymbol() ); }

    /**
     *  <p>{@summary Validates the given value, based on the type of the
     *  dimension.}</p>
     *  <p>This method will be called by the constructors always with the
     *  {@linkplain #baseUnit() base unit}
     *  value just before the value will be initialised.</p>
     *
     *  @param  value   The value in base units.
     *  @return The value.
     *  @throws IllegalArgumentException    The validation failed.
     */
    private final BigDecimal validate( final BigDecimal value ) throws IllegalArgumentException
    {
        if( !m_Validator.test( m_Unit, requireNonNullArgument( value, "value" ) ) )
        {
            //noinspection CallToNumericToString
            throw new IllegalArgumentException( """
                Unit %2$s: Value %3$s is invalid for base unit "%1$s"\
                """.formatted( m_Unit.baseUnit().name(), m_Unit.name(), value.toString() ) );
        }

        //---* Done *----------------------------------------------------------
        return value;
    }   //  validate()
}
//  class ValueBase

/*
 *  End of File
 */